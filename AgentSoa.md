# Agent SOA

> **Starting a new chat?** Saying *"Read AgentSoa.md"* is enough — this file is
> the full brief for the feature. `CLAUDE.md` also links here, so it will be
> found even if the name is typed loosely.
>
> **Current state:** complete and in use. The Agent filter is deliberately
> still **single-select on screen**, but the whole stack beneath it already
> accepts a comma-separated list of agents — see §5.

> ## ⚠ Maintenance rule — keep this file current
>
> **Any change to Agent SOA must be written back into this file in the same
> turn as the change itself.** Not "later", not "if asked". The owner works on
> this feature from several machines and chats, so a future session has this
> document and nothing else — if the code moves and this does not, the file
> becomes actively misleading rather than merely stale.
>
> Concretely, when you change Agent SOA:
>
> 1. Update the section the change belongs to (§1 file map, §2 data flow,
>    §3 decisions, §4 traps, §5 multi-select, §6 scripts, §7 mapping).
> 2. Add a dated entry to the **Change log** at the foot of this file, saying
>    *what* changed and *why* — the why is the part code cannot carry.
> 3. If the change alters a stated decision, correct the decision in place.
>    Do not leave the old statement standing next to the new one.
> 4. If the change was requested and then abandoned, say so — a documented
>    "we chose not to" is worth as much as a feature.

Finance → Reports → Receivable → **Agent SOA** (form code `F3899`, state
`app.finance.reports.receivable.agentSoa`).

Shows one agent's **payer (receivable)** and **supplier (payable)** position
together, in a single consolidated row, with a transaction breakup and a
Statement Of Account popup per party.

It is a **read-only** report built entirely on top of the two existing engines.
No existing table, function, screen or Java class was modified.

---

## 1. Where everything lives

| Layer | Path |
|---|---|
| DB scripts | `dbscripts/agentSoa/00_run_all.sql` → `01` table, `02` functions, `03` menu, `04` rights |
| Java | `src/com/feedertech/finance/reports/agentsoa/` |
| Screen | `webapp/views/finance/reports/agentSoa.jsp` |
| Controller | `webapp/js/app/finance/reports/agentSoaCtrl.js` |
| Styles | `webapp/css/agent-soa.css` |
| Wiring | state in `webapp/js/app/finance/finance.js`; stylesheet link in `webapp/views/layout/styles.jsp`; also listed in `Gruntfile.js` |

> The stylesheet must be listed in **both** `styles.jsp` (which the running app
> actually uses — it links individual files) and `Gruntfile.js` (which builds
> the minified `styles.css`). Those two lists have drifted historically.

---

## 2. Data flow

```
agent_soa_mapping (payer, supplier, emp)
        │
        └── fn_agent_soa_mapping(p_agent)          ← ONLY reader of that table
                 │
                 ├── fn_agent_soa_breakup(...)     ← every transaction, tagged PAYER / SUPPLIER
                 │        ├── vw_soa(...)                        (SOA Customer engine)
                 │        └── vw_supplier_ageing_report_aed(...) (Payable AgeWise engine)
                 │
                 └── fn_agent_soa_consolidated(...) ← ONE ROW PER AGENT, aggregated
                                                      from fn_agent_soa_breakup

Statement Of Account popups (per party, not per agent):
    fn_agent_soa_payer_statement    / fn_agent_soa_payer_ageing
    fn_agent_soa_supplier_statement / fn_agent_soa_supplier_ageing
```

`fn_agent_soa_consolidated` is deliberately aggregated **from the breakup**, so
a row's amounts can never disagree with the breakup that expands underneath it.

---

## 3. Decisions that are not obvious from the code

- **An agent IS a supplier.** There is no agent-code column; the dropdown is
  `SELECT DISTINCT supplier FROM agent_soa_mapping`. One supplier may map to
  several payers. `emp` is informational and filters nothing.
- **Signs are owned in SQL, never in Java.** Three `>>> SIGN HOOK (SUPPLIER) <<<`
  points in `02_agent_soa_functions.sql` negate the payable side so a purchase
  invoice (`MPIN`) reads negative and a credit note (`MPCN`) reads positive.
  That negation also flips `MBP` / `MBR` payment vouchers, which is what keeps
  the column internally consistent. Net is therefore a plain sum.
- **Java only groups, totals and formats.** It never re-derives an outstanding
  figure.

---

## 4. Two traps in the pre-existing code

**The ageing bucket column names lie.** `fn_payer_ageing_summary` and
`fn_supplier_ageing_summary_temp` return `days0to15, days16to30, days31to45,
days46to60, above60, above90, above100, above120`, but their source functions
deliberately remap them. The real buckets are **0‑7, 8‑15, 16‑30, 31‑60, 61‑90,
91‑120, 121‑150, >150** — identical on both sides. `above180` is hardcoded `0`
and is dead. `unadjusted` is the sum of negative balances; it **overlaps** the
buckets and is not additive with them. Agent SOA's own functions return
honestly named columns instead.

**Company filtering differs between the two sides.**

| Chain | Company | CSV list |
|---|---|---|
| Supplier (`view_payment_info_submit_test_new_payable`) | applied | **yes**, natively |
| Payer statement (`fn_payer_soa_breakup` → `recagw_soa_base`) | **ignored entirely** | n/a |
| Payer ageing (`recagw_soa`) | applied, but with scalar `=` | **no** — a list silently returns **all zeros** |

So `fn_agent_soa_payer_statement` applies company itself (resolving each
document back to its own header's company column), and
`fn_agent_soa_payer_ageing` buckets directly off `recagw_soa_base` with a real
`ANY(...)` list test rather than calling the legacy footer function.

The supplier chain **fails closed** on a blank company — zero rows, no error —
so the wrappers raise instead.

---

## 5. Making the Agent filter multi-select

Deliberately **not done on screen** — the control is still single-select, by
request. Everything underneath it already accepts a comma-separated list, so
the switch is a UI-only change whenever you want it.

What already handles a list:

| Layer | How |
|---|---|
| `fn_agent_soa_mapping` | splits `p_agent` on commas; returns `agent` as its own column |
| `fn_agent_soa_breakup` | iterates `(agent, party)` pairs, so each row carries its own agent |
| `fn_agent_soa_consolidated` | `GROUP BY` agent → **one row per agent** |
| `AgentSoaServiceImpl` | `buildSummary` and `exportAgentSoaExcel` iterate the row list |
| The grid | binds to a list, so N agents render as N rows |

Verified: `fn_agent_soa_consolidated('C0001','VEMI0011,VALM0004', …)` returns
two rows with each agent's payers and suppliers correctly separated, while a
single agent returns exactly what it returned before.

Only two UI edits remain, both marked **`MULTI-SELECT SWITCH POINT`**:

1. `webapp/views/finance/reports/agentSoa.jsp` — swap the `<selectivity>` Agent
   control for the multiselect markup the Company filter already uses.
2. `webapp/js/app/finance/reports/agentSoaCtrl.js` — join the selection with
   commas into `agentSoa.agentCode`, mirroring the Company `onChange` handler.

The statement popups are unaffected; they take one party, and the screen
already passes the specific payer or supplier that was clicked.

---

## 6. Running the scripts

```bash
cd dbscripts/agentSoa
psql -h localhost -U postgres -d marsa_02_10 -v ON_ERROR_STOP=1 -f 00_run_all.sql
```

Every script is idempotent — re-running is a no-op (`INSERT 0 0`). Script `04`
grants Agent SOA to everyone who already holds the matching right on SOA
Customer (`F0024`); skip it and use the User Rights screen instead if you
prefer. Without rights the menu entry stays hidden **and the Company dropdown
comes back empty**, because that list is driven by
`company_user → user_rights_new → form_property`.

`user_rights_new` carries a pre-existing backup trigger writing to
`bk.user_rights_new`; where that schema is absent it raises a WARNING per row
and the insert still succeeds. Not from these scripts.

---

## 7. Populating the mapping

```sql
INSERT INTO agent_soa_mapping (payer, supplier, emp)
VALUES ('PEMI0020', 'VEMI0011', 'M004');
```

`payer` = `payer_master.acct_head_code`, `supplier` = `vendor_master.acct_head_code`,
one row per pair. Adding columns later is safe: `fn_agent_soa_mapping` selects
named columns and is the only reader.

---

## 8. Change log

Newest first. Add an entry for **every** change to Agent SOA — see the
maintenance rule at the top of this file.

### 2026-10-03 — Multi-select readiness (functions only, UI untouched)

`fn_agent_soa_mapping` now splits `p_agent` on commas and returns `agent` as
its own column; `fn_agent_soa_breakup` iterates `(agent, party)` pairs so each
row carries its own agent; `fn_agent_soa_consolidated` groups by agent and
returns one row per agent. `buildSummary` and `exportAgentSoaExcel` iterate the
row list instead of reading row 0.

*Why:* the owner intends to switch the Agent filter to multi-select himself
later and asked that the functions already accept it. The screen was
deliberately **left single-select** — see §5.

### 2026-10-03 — Payer and supplier merged into one row

The consolidated grid went from one row per party to **one row per agent**,
carrying `Payer | Supplier | Receivable | Payable | Net`, each party cell
colour tinted and individually clickable. Expanding shows two colour coded
blocks, each keeping its own source report's column set.

Dropped at the same time: the grid pager and its footer total row. With one
row per agent and a single-select Agent filter the table is always exactly one
row, so both were duplication.

*Why:* seeing the same company listed twice, once as payer and once as
supplier, read as redundant.

### 2026-10-03 — Payable side sign flipped

Purchase invoices (`MPIN`) now show **negative** and purchase credit notes
(`MPCN`) **positive**, via a single `v_supplier_sign = -1` constant repeated at
three `>>> SIGN HOOK (SUPPLIER) <<<` points. The source engines store `MPIN`
positive and `MPCN` negative, so one negation produces both.

Side effect, intended: Net Agent Position stopped being `receivable + payable`
and became a true net. Also flips `MBP` / `MBR` payment vouchers, which is what
keeps the column internally consistent.

*Why:* the correct accounting presentation for this report. Done in SQL
because the owner owns the sign convention at function level.

### 2026-10-03 — Two display fixes

`panel-body` lost `float-left` (it shrink-wrapped the panel to half the page),
and `agent-soa.css` was added to `webapp/views/layout/styles.jsp` — it had only
been registered in `Gruntfile.js`, which builds a bundle this layout does not
use, so none of the styling had ever loaded.

### 2026-10-02 — Initial build

Table, functions, Java module, screen, menu registration and rights. Built as
two separate sections (receivable then payable) before the merge above.
