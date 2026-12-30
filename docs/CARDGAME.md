# Card game (working title: Forbidden Library)

A multiplayer card game for three to six players, played at a web table. The rules come from the
core rulebook v0.1 and the cards from `src/main/resources/cardgame/cards.json`. The working title
stays out of code names: packages, tables and routes say `cardgame`.

This file is the contract between the backend and the clients, and the map of the code.

## Where the code is

The handoff asks for four modules. This repository is one Maven module, so they are four packages
under `com.almonium.cardgame`, and `CardgameArchitectureTest` holds the dependency rule that a
module boundary would have held.

| Package | Holds | May depend on |
| --- | --- | --- |
| `engine` | State, rules, legal actions, card effects, the per-seat view | Kotlin, a JSON parser, the schema validator |
| `bots` | The random bot | `engine` |
| `sim` | Bot-against-bot runner, the table invariants | `engine`, `bots` |
| `server` | Rooms, WebSocket, storage, bots' turns | everything above, Spring, Postgres |

The engine is five calls on `Engine`: `newGame`, `decision`, `apply`, `interrupts`, `viewFor`.
The same seed and the same actions always give the same game.

## REST: rooms

All routes need a signed-in user. Paths are under the API context path (`/v1`).

| Call | Body | Returns |
| --- | --- | --- |
| `GET /cardgame/cards` | | The card data, exactly `cards.json` |
| `GET /cardgame/rooms` | | `Room[]`: the caller's rooms that are not finished, newest first |
| `POST /cardgame/rooms` | `{"seats": 4}` | `Room`, with the caller in seat 0 as host |
| `GET /cardgame/rooms/{id}` | | `Room` |
| `POST /cardgame/rooms/{id}/join` | | `Room`, with the caller in the first free seat |
| `POST /cardgame/rooms/{id}/leave` | | `204`. Only while the room is in the lobby |
| `POST /cardgame/rooms/{id}/bots` | | `Room`, with a bot in the first free seat. Host only |
| `DELETE /cardgame/rooms/{id}/seats/{seat}` | | `Room`. Host only, lobby only: empties a seat |
| `POST /cardgame/rooms/{id}/seats/{seat}/autopilot` | `{"on": true}` | `Room`. While the game runs: a bot plays that member's seat until it is switched off. The member themself or the host |
| `POST /cardgame/rooms/{id}/start` | | `Room` with status `ACTIVE`. Host only, every seat filled |

```json
{"id": "0198f1c2-...", "status": "LOBBY", "seats": 4, "hostSeat": 0, "youSeat": 0,
 "players": [{"seat": 0, "userId": "0197...", "username": "olena", "avatarUrl": null, "bot": false},
             {"seat": 1, "userId": null, "username": "Bot 1", "avatarUrl": null, "bot": true}],
 "createdAt": "2026-12-02T00:10:00Z", "result": null}
```

A seat with `"bot": true` and a `userId` is a member's seat that a bot is playing for now: the
member still sees their hand and may take the seat back. `status` is `LOBBY`, `ACTIVE` or `FINISHED`. `seats` is 3 to 6. `youSeat` is null for a signed-in
user who has not joined. `result` is `{"winners": [2], "reason": "clock", "levels": [4, 6, 8, 3]}` once finished.
The room lists final levels in seat order for the shared results. Only `winners` decides the win,
including ties and duels. A rematch starts a new room with the same capacity through the ordinary
create call. Everyone else chooses whether to join. Errors
follow the API's usual shape: 404 for an unknown room, 403 for a host-only call, 409 for a full
room or a room in the wrong status.

## WebSocket: the table

One socket at `/cardgame/ws` (so `wss://<api>/v1/cardgame/ws`). The browser's session cookie signs
the handshake in; there is no token in the URL. Every frame is one JSON object.

### Client to server

```json
{"type": "sync", "gameId": "0198f1c2-...", "lastSeq": 0}
{"type": "action", "gameId": "0198f1c2-...", "decisionId": 412, "action": {"type": "play_card", "card": 57, "targets": {"side": "monsters"}}}
{"type": "interrupt", "gameId": "0198f1c2-...", "seq": 1290, "action": {"type": "play_card", "card": 12, "targets": {"seat": 2}}}
```

- `sync` subscribes the socket to a room and asks for its current state. Send it on connect and
  after every reconnect. `lastSeq` is the last `seq` the client has seen, or 0.
- `action` answers the pending decision. It is accepted only from the seat that owns the decision
  and only with the current `decisionId`.
- `interrupt` plays a card out of turn. It is accepted only outside a fight, while the pending
  decision is a turn-level one, and only with an action from the `interrupts` list.

### Server to client

```json
{"type": "room", "room": { }}
{"type": "update", "gameId": "0198f1c2-...", "seq": 1291,
 "events": [{"type": "card_played", "seat": 1, "card": 109, "def": "dramatic_pause", "side": "monsters"},
            {"type": "totals_changed", "fighters": 14, "monsters": 16}],
 "view": { },
 "decision": {"id": 413, "kind": "FIGHT_ACTION", "legalActions": [{"type": "pass"}], "context": {}},
 "waitingFor": 0,
 "interrupts": []}
{"type": "rejected", "gameId": "0198f1c2-...", "reason": "stale_decision", "currentDecisionId": 413}
```

- `room` is sent on `sync` and whenever the lobby changes (a seat filled, the game started).
- `update` is sent to every seat after each applied action, and on `sync` once the game has
  started. `seq` rises by one per applied action. `events` are the events since that client's last
  update, with other players' hidden cards stripped. `view` is the whole table as that seat may
  see it. `decision` is present only in the message to the seat that must act; everyone else gets
  `"decision": null`. `waitingFor` is the seat everybody is waiting for. `interrupts` is what this
  seat may play out of turn right now, usually empty.
- `rejected` answers an action that was not applied. Reasons: `stale_decision`, `not_your_decision`,
  `illegal_action`, `not_in_game`, `game_over`, `bad_message`. A repeat of an action that was
  already applied is ignored and answered with the current `update`.

A spectator (a signed-in user who is not seated) gets the public view with `"you": null`.

A client ignores an `update` whose `seq` is lower than one it has already shown: the answer to a
`sync` can arrive just after a newer update. The table lives in the process that holds the socket.
While two application slots run side by side during a deploy, a move made through the other slot
reaches a client only when it next syncs, which it does on every reconnect.

Bots are seats with no member. The server plays them with `SimpleBot`, one move at a time, after a
short pause (`cardgame.bot-delay-ms`, 900 by default) so that people can follow the table.

### The view

Cards are named by instance id (`card`) and definition id (`def`). `def` is the `id` of an entry in
the card data, where the name, text and numbers are.

```json
{"you": {"seat": 3, "level": 2,
         "hand": [{"card": 171, "def": "collector"}, {"card": 96, "def": "book_cart"}],
         "objectives": [{"card": 196, "def": "objective_win_despite_sabotage"}],
         "handLimit": 6, "topBook": null},
 "players": [{"seat": 0, "level": 2, "handCount": 2, "hand": null,
              "gear": [{"card": 84, "def": "throne_of_overdue_books", "boost": "annotation", "permit": false, "active": true, "bonus": 7}],
              "gearBonus": 7,
              "roles": [{"card": 170, "def": "editor"}],
              "attached": [{"card": 51, "def": "tongue_tied"}],
              "statuses": [{"name": "no_one_shots", "amount": 0}],
              "objectiveCount": 2, "completed": []}],
 "turn": 9, "activeSeat": 3, "firstSeat": 3, "phase": "PREPARE",
 "bookDeckCount": 75, "treasureDeckCount": 71,
 "bookDiscard": [{"card": 161, "def": "critic"}], "treasureDiscard": [],
 "activeEvents": [{"card": 190, "def": "silence_please", "openedBy": 1, "rule": "no_curses"}],
 "fight": {"fighter": 3, "helpers": [{"seat": 1, "treasure": 1, "noReward": false}],
           "monsters": [{"key": 0, "card": 7, "def": "wedding_crasher", "level": 4, "treasure": 2,
                         "enhancers": [{"card": 119, "def": "annotated_edition"}], "isCopy": false}],
           "modifiers": [{"card": 109, "def": "dramatic_pause", "side": "MONSTERS", "amount": 2, "by": 0}],
           "fighters": 3, "monstersTotal": 6, "doubleDown": false, "toAct": 2, "step": "actions",
           "cardsPlayed": {"0": 1}, "monsterSideSeats": [0]},
 "waitingFor": 3, "waitingKind": "PREPARE", "finalRound": false, "result": null}
```

- `players` lists every seat, the viewer included. `hand` is null unless the hand is the viewer's
  own or is face up (The Butler, or a revealed hand).
- `phase` is `SETUP`, `PREPARE`, `OPEN_BOOK`, `PHASE_THREE`, `END_TURN` or `OVER`.
- `fight` is null outside a fight. A modifier with no `card` is a Critic's paid +1. A copy made by
  Double Booking carries the `card` of the monster it copies and `"isCopy": true`.
- A monster's `level` is null until its level rule has set it
  (Untested Prototype rolls after every player has passed). `key` names a monster inside the fight.
- `you.topBook` is the top card of the book deck, shown to a Librarian in phase 1 of their turn.
- The discard piles are whole and in order, last card on top: anyone may look through them.

### Decisions

`kind` is one of `SETUP`, `PREPARE`, `OPEN_BOOK`, `PASS_OR_FIGHT`, `PAY_TOLL`, `PHASE_THREE`,
`END_TURN`, `DOUBLE_DOWN`, `FIGHT_ACTION`, `ANSWER_HELP`, `ANSWER_TRADE`, `RESPOND`, `RUN_ORDER`, `RUN_AWAY`,
`CHOOSE_CARDS`, `CHOOSE_PLAYER`, `CHOOSE_OPTION`, `CHARITY`, `SHARE_WIN`.

A client never has to know the rules. It sends back one object from `legalActions`, unchanged.
`context` says what the question is about:

| Kind | `context` | What the actions mean |
| --- | --- | --- |
| `SETUP` | `for`: `return_objective` or `starting_table` | Return one of three objectives (`choose` with `cards`), then put gear and a role on the table or `pass` |
| `PREPARE` | | Phase 1. Table actions, then `open_book` (or `pass` when no book can be opened) |
| `OPEN_BOOK` | `opened`: def | The opener holds Turn the Page: play it or `pass` to keep the book |
| `PASS_OR_FIGHT`, `PAY_TOLL` | `monster`: def | Before a fight: `choose` `fight` or `pass`, `pay_gold`, Tame, or the Saucer of Milk |
| `PHASE_THREE` | | `look_for_trouble`, `second_draw`, table actions, or `pass` when the deck is empty |
| `END_TURN` | | Phase 4. Table actions, then `pass` to end the turn |
| `DOUBLE_DOWN` | | `double_down` with `declare` true or false |
| `FIGHT_ACTION` | | One action in the fight, or `pass` |
| `ANSWER_HELP` | `fighter`, `treasure` | `answer_help` with `accept` |
| `ANSWER_TRADE` | `from`: the seat that offers; `give`: the cards it gives; `take`: the cards it asks for, each `{card, def}` | `answer_trade` with `accept` |
| `RESPOND` | `to`: a def, `run_away` or `die`; with a def, `card`: the instance being answered, `by`: the seat that played it, `target`: the seat it is aimed at, when there is one; with `run_away`, `runner`: seat; with `die`, `roll` and `roller` | Nullifier, Reflect, Dead End or Poetic Licence, or `pass` |
| `RUN_ORDER` | `monsters`: keys | Which monster to run from next: `choose` with `option` = key |
| `RUN_AWAY` | `monster`, `need` (the face the die must show or beat), and `bonus` before the roll or `roll` after it | Before a roll: Emergency Exit, Fire Exit Key, the Poet's discard, or `choose` `roll`. After a failed roll: the Ghostwriter's reroll or `pass` |
| `CHOOSE_CARDS` | `for`, `from` (whose cards), `count`, `to` (the seat that receives, when there is one) | Pick one card: `discard`, `give_card`, `lose_gear`, `fit_gear`, `give_gear`, `steal_gear`, `lose_role`. `give_gear` and `steal_gear` may carry genres after a colon: `give_gear:fantasy,scifi` |
| `CHARITY` | `for`: `charity`, `count` | Give one card over the hand limit away, to `seat` when several players are tied for lowest |
| `CHOOSE_PLAYER` | `for`: `chain_letter` | `choose` with `seat` |
| `CHOOSE_OPTION` | `options`, or `for`: `light_fingers` or `payback` | `choose` with `option` |
| `SHARE_WIN` | `tied`: seats | `choose` `share` or `duel` |

### Actions

| Type | Fields |
| --- | --- |
| `equip` | `card`, `replaces` |
| `unequip` | `card` |
| `attach_boost` | `boost`, `gear` |
| `sell` | `cards`, `doubled` |
| `pay_gold` | `cards`, `forCard` |
| `play_role` | `card`, `replaces` |
| `open_book`, `second_draw`, `pass` | none |
| `look_for_trouble` | `monster` |
| `double_down` | `declare` |
| `ask_help` | `seat`, `deal`: `{"treasure": 1}` |
| `answer_help` | `accept` |
| `propose_trade` | `to`, `give`, `take`: gear on the two tables, by instance id |
| `answer_trade` | `accept` |
| `play_card` | `card`, `targets`: `{"seat", "side", "monster", "card"}`, `option` |
| `use_ability` | `role`, `ability`, `cost`, `targets` |
| `choose` | `cards`, `seat`, `option` |

Four actions may be built by a person and need not be in the list: `sell` with any items worth
1,000 gold, `pay_gold` with any items that cover the price, `ask_help` with any split of the
treasure, and `propose_trade`. A trade is never listed. The seat whose decision it is sends it as an
`action`; any other seat sends it as an `interrupt`. It is accepted while the pending decision is a
turn-level one (`PREPARE`, `PHASE_THREE`, `END_TURN`) and there is no fight. The server checks them against the same rules. Everything else must match a listed
action exactly. In `play_card`, `targets.side` is `fighter` or `monsters`, `targets.monster` is a
monster's `key`, and `option` is `add` or `defend` for a monster card.

### Events

Each event has a `type` and a flat payload. A card that only its owner may see arrives without
`card` and `def` for everyone else.

| Group | Types |
| --- | --- |
| Game and turn | `game_started`, `turn_started`, `phase_changed`, `game_over` |
| Cards | `card_drawn`, `book_opened`, `card_played`, `card_cancelled`, `card_discarded`, `card_moved`, `hand_revealed`, `curse_applied` |
| Player | `level_changed`, `gear_changed`, `role_changed`, `status_added`, `status_removed`, `objective_completed`, `checkpoint_fall` |
| Fight | `fight_started`, `monster_added`, `monster_removed`, `help_asked`, `help_answered`, `helper_left`, `fighter_changed`, `double_down`, `totals_changed`, `fight_won`, `fight_lost`, `fight_ended`, `die_rolled`, `die_set`, `escaped`, `caught` |
| Table | `event_started`, `event_ended`, `trade_proposed`, `trade_done`, `trade_declined` |

Common fields: `seat` (who it happened to or who did it), `card`, `def`, `from`, `to`, `roll`,
`purpose` (of a die: `run_away`, `rough_draft`, `penalty`, `saucer`, `light_fingers`), `reason`.

| Event | Fields beyond the common ones |
| --- | --- |
| `card_played` | `targetSeat`, `side`, `monster` (key), `option`; a Nullifier carries `against`: the def it cancels |
| `card_drawn` | `deck`: `book`, `treasure` or `book_discard`; `card` and `def` only when the draw was face up or is yours |
| `card_moved` | `from` and `to` are seats, or `to` is `book_deck` or `book_deck_top`; `reason`: `charity` |
| `gear_changed` | `card` and `def` when a piece was put down; `attachedTo`: the def a boost was attached to |
| `role_changed` | `roles`: the defs the seat now holds |
| `level_changed` | `from`, `to`, `reason`: `fight`, `sell`, `card`, `effect`, `objective`, `underdog`, `shared_glory`, `checkpoint`, `drop_to_lowest`, `double_down`, `fire_exit_key` |
| `status_added`, `status_removed` | `name`: `fight_modifier`, `run_away_modifier`, `no_one_shots`, `no_help`, `may_not_open_book`, `hand_revealed`, `must_help`; `amount` |
| `fight_started` | `fighter`, `card`, `def` |
| `fight_won`, `fight_lost` | `fighter`, `fighters`, `monsters` (the two totals); `fight_won` also `helpers` |
| `fight_ended` | `outcome`: `resolved`, `tamed`, `passed`, `toll` or `empty` |
| `escaped` | `def` of the monster, `how`: `roll`, `reroll` or `no_roll` |
| `caught` | `def` of the monster |
| `monster_added` | `def`, `by`, `copy` |
| `monster_removed` | `def`, `reason`: `defended` or `charmed` |
| `hand_revealed` | `seat` whose hand, `to` who looks; `cards` only for the seat that looks |
| `trade_proposed`, `trade_done` | `from`, `to`, `give` and `take` as lists of defs |
| `trade_declined` | `from`: the seat that offered, `to`: the seat that declined |
| `game_over` | `winners`, `reason`: `level_10`, `clock`, `shared`, `duel`, `gold` or `stopped` |

## Storage

| Table | Columns | Purpose |
| --- | --- | --- |
| `cardgame` | `id`, `host_user_id`, `seats`, `config`, `seed`, `cards_version`, `status`, `seq`, `result`, `created_at`, `finished_at` | One row per room and game |
| `cardgame_player` | `game_id`, `seat`, `user_id`, `bot` | Who sits where. A bot has no user |
| `cardgame_action` | `game_id`, `seq`, `seat`, `action`, `created_at` | The ordered log. Replaying it from the seed rebuilds any state |
| `cardgame_snapshot` | `game_id`, `seq`, `state` | The latest state only, overwritten after each action. `json`, not `jsonb`, so the order of its maps survives |

A bug report is a game id: `CardgameReplayTest` shows how the log replays step by step.

## Running the simulator

The simulator needs no database. From the repository root, after `./mvnw -q compile`:

```bash
./mvnw -q exec:java -Dexec.mainClass=com.almonium.cardgame.sim.Simulator \
  -Dexec.args="5000 4 1 out.jsonl simple"
```

The arguments are the number of games, the number of players, the first seed, the output file
(`-` for none) and the bot type (`random` or `simple`). It writes one JSON line per game with the
fields of the handoff's "Written per game" table, and it checks after every action that each card
is in exactly one place, that levels, slots and caps hold, and that the game has a decision or a
result.

First figures, 2 December 2026, four players, one core of the development laptop:

| Measure | Random bots | Simple bots |
| --- | --- | --- |
| Games per second | about 165 | about 135 |
| Turns per game | 61 | 52 |
| Ends at level 10 | 1% | 41% |
| Ends on the clock, one winner | 53% | 44% |
| Ends on the clock, tied at the top | 46% | 15% |

Simple bots win 44% of their fights, take a helper in 23% of them and play about 8 cards a game.
That is too few cards to say anything about Nullifier, and they never play a curse, so the
handoff's target of 5% to 10% of cards cancelled cannot be read off yet. Among their winners the
Critic is over-represented (17% of winners against 12% of role-turns held) and the Bookseller
under-represented (10% against 13%); the other six roles sit within two points of their share.
These numbers describe this bot, not the game. They are a baseline for the rule-based bots the
handoff plans.

## Choices made while building

These are decisions the rulebook or the handoff left open. Each is a starting value to confirm.

- **Next in line has a limit.** Time Paradox goes back on top of the book deck at most three
  times (`GameConfig.nextInLineReturns`). With no limit, a table that cannot beat it met it every
  turn and half of all random-bot games never ended.
- **Response prompts skip seats with no answer.** Only a seat that holds a Nullifier (or the
  target's Reflect or Fire Exit Key) is asked. This is fast, and it shows the table who holds no
  answer. The handoff's fixed short pause on the server is not built.
- **A seat with nothing to play passes by itself** in the fight loop.
- **Phase 4 is a decision.** After the fight the player may still put gear down and sell before
  the hand is cut, so `END_TURN` exists beside the handoff's kinds. `RUN_AWAY` and `SETUP` are
  added the same way.
- **Table actions are capped at 24 per phase** (`managementActionsPerPhase`), so a phase always ends.
- **The help deal is a treasure count only.** Gear moving either way in a deal is not built. The
  helper draws their share from the deck; nobody picks particular cards.
- **Trading is gear for gear.** Either list may be empty, so a gift is a trade. Traded gear lands
  on the new owner's table if it fits and they may use it, otherwise in their hand. The whole table
  may propose six trades in one turn (`tradeOffersPerTurn`), so offers cannot hold a turn up. A
  trade does not count toward the objective "take a piece of gear from another player". Bots
  refuse every trade.
- **The final duel compares level and gear only.** Cards are not played in it.
- **A junk curse in a hand is always stuck**, however it got there, and is never cast from hand.
- **The Editor's passive works on the second draw only**, not on treasure drawn face down.
- **Checked Out, opened from a book,** moves one piece of gear of the opener's choice, not all.
- **Stolen and given gear lands on the new owner's table if it fits**, otherwise in their hand.
- **The modules of step 5 are not built.** A game that switches one on is refused at the start.
