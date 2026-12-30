<%-- 		<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%> --%>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
						<input type="hidden" id="userId" value="${user.userId}">
						<input type="hidden" id="userName" value="${user.username}">
	<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>

<style>
/* ================== MARSALINER IT SUPPORT - PREMIUM DASHBOARD ================== */

.its2-wrap {
	background: radial-gradient(1200px 600px at 10% -10%, #e7edf8 0%, transparent 60%),
				radial-gradient(1000px 500px at 110% 10%, #eefaf4 0%, transparent 55%),
				linear-gradient(180deg, #f3f6fc 0%, #eef2f8 100%);
	padding: 10px 14px 20px 14px;
	min-height: 100vh;
	font-family: "Segoe UI", -apple-system, BlinkMacSystemFont, Roboto, sans-serif;
}

/* =========== Hero / Breadcrumb =========== */
.its2-hero {
	background: linear-gradient(120deg, #1e2a4a 0%, #2c3e67 45%, #3b5998 100%);
	color: #fff;
	padding: 10px 18px;
	border-radius: 10px;
	margin-bottom: 12px;
	box-shadow: 0 4px 14px rgba(27,46,94,0.18);
	position: relative;
	overflow: hidden;
}
.its2-hero::before {
	content: "";
	position: absolute; right: -40px; top: -40px;
	width: 180px; height: 180px;
	background: radial-gradient(circle, rgba(255,255,255,0.14) 0%, transparent 70%);
	border-radius: 50%;
}
.its2-hero::after {
	content: "";
	position: absolute; left: 30%; bottom: -60px;
	width: 220px; height: 220px;
	background: radial-gradient(circle, rgba(108,127,216,0.25) 0%, transparent 70%);
	border-radius: 50%;
}
.its2-hero-inner {
	position: relative; z-index: 2;
	display: flex; align-items: center; justify-content: space-between;
	flex-wrap: wrap; gap: 12px;
}
.its2-hero-title {
	display: flex; align-items: center; gap: 14px;
}
.its2-hero-title .its2-hero-icon {
	width: 34px; height: 34px; border-radius: 9px;
	background: rgba(255,255,255,0.14);
	display: inline-flex; align-items: center; justify-content: center;
	font-size: 14px; backdrop-filter: blur(10px);
	box-shadow: 0 4px 10px rgba(0,0,0,0.14);
}
.its2-hero-title h2 {
	margin: 0; font-size: 14px; font-weight: 700; letter-spacing: 0.2px;
}
.its2-hero-title p {
	margin: 1px 0 0 0; font-size: 10.5px; opacity: 0.8; font-weight: 500;
}
.its2-crumb {
	font-size: 11px; opacity: 0.9; letter-spacing: 0.4px;
	background: rgba(255,255,255,0.12);
	padding: 4px 12px; border-radius: 14px;
	font-weight: 600;
}
.its2-crumb i { margin: 0 6px; opacity: 0.65; }

/* =========== Top Row: Chart + KPI Cards together =========== */
.its2-top-row {
	display: grid;
	grid-template-columns: 300px 1fr;
	gap: 10px;
	margin-bottom: 12px;
	align-items: stretch;
}
.its2-kpi-grid {
	display: grid;
	grid-template-columns: repeat(3, minmax(0,1fr));
	grid-auto-rows: 1fr;
	gap: 10px;
}
@media (max-width: 1400px) {
	.its2-top-row { grid-template-columns: 280px 1fr; }
}
@media (max-width: 1100px) {
	.its2-top-row { grid-template-columns: 1fr; }
}
@media (max-width: 768px)  {
	.its2-kpi-grid { grid-template-columns: repeat(2, minmax(0,1fr)); }
}

.its2-kpi {
	position: relative;
	border-radius: 12px;
	padding: 10px 12px 10px 12px;
	cursor: pointer;
	overflow: hidden;
	color: #fff;
	min-height: 78px;
	transition: transform 0.25s cubic-bezier(.2,.8,.2,1), box-shadow 0.25s ease;
	box-shadow: 0 4px 12px rgba(27,46,94,0.10), 0 1px 4px rgba(27,46,94,0.06);
	border: 1px solid rgba(255,255,255,0.25);
	display: flex;
	flex-direction: column;
	justify-content: space-between;
}
.its2-kpi::before {
	content: "";
	position: absolute; inset: 0;
	background: linear-gradient(135deg, var(--c1), var(--c2));
	z-index: 0;
}
.its2-kpi::after {
	content: "";
	position: absolute;
	width: 140px; height: 140px;
	right: -40px; top: -40px;
	background: radial-gradient(circle, rgba(255,255,255,0.22) 0%, transparent 70%);
	border-radius: 50%;
	z-index: 0;
}
.its2-kpi > * { position: relative; z-index: 1; }
.its2-kpi:hover {
	transform: translateY(-6px);
	box-shadow: 0 18px 38px rgba(27,46,94,0.25), 0 4px 10px rgba(27,46,94,0.1);
}
.its2-kpi.active {
	transform: translateY(-4px);
	outline: 3px solid rgba(255,255,255,0.55);
	outline-offset: 0;
	box-shadow: 0 22px 42px rgba(27,46,94,0.32);
}
.its2-kpi.active::before {
	filter: brightness(1.08) saturate(1.15);
}

.its2-kpi-head {
	display: flex; align-items: center; justify-content: space-between;
}
.its2-kpi-icon {
	width: 28px; height: 28px; border-radius: 8px;
	background: rgba(255,255,255,0.22);
	display: inline-flex; align-items: center; justify-content: center;
	font-size: 13px;
	color: #ffffff;
	backdrop-filter: blur(8px);
	box-shadow: 0 3px 8px rgba(0,0,0,0.12);
	transition: transform 0.4s ease;
}
.its2-kpi-icon i { color: #ffffff !important; }
.its2-kpi:hover .its2-kpi-icon { transform: rotate(-8deg) scale(1.08); }

.its2-kpi-label {
	font-size: 9px;
	font-weight: 700;
	text-transform: uppercase;
	letter-spacing: 0.8px;
	opacity: 0.92;
	padding: 2px 7px;
	background: rgba(255,255,255,0.18);
	border-radius: 8px;
	backdrop-filter: blur(6px);
}

.its2-kpi-count {
	font-size: 24px;
	font-weight: 800;
	letter-spacing: -0.6px;
	line-height: 1;
	margin: 6px 0 1px 0;
	text-shadow: 0 2px 8px rgba(0,0,0,0.14);
}
.its2-kpi-title {
	font-size: 10.5px;
	font-weight: 600;
	letter-spacing: 0.2px;
	opacity: 0.94;
	margin: 0;
	white-space: nowrap;
	overflow: hidden;
	text-overflow: ellipsis;
}
.its2-kpi-trend {
	margin-top: 8px;
	font-size: 10.5px;
	font-weight: 600;
	opacity: 0.85;
	display: flex; align-items: center; gap: 4px;
}

/* Card Colours */
.its2-kpi.c-assigned { --c1:#f7971e; --c2:#ff5858; }
.its2-kpi.c-open     { --c1:#11998e; --c2:#38ef7d; }
.its2-kpi.c-closed   { --c1:#d53369; --c2:#8b3dff; }
.its2-kpi.c-pends    { --c1:#eb3349; --c2:#f45c43; }
.its2-kpi.c-pendu    { --c1:#1e3c72; --c2:#2a67cc; }
.its2-kpi.c-total    { --c1:#0ba360; --c2:#3cba92; }

/* =========== Chart Panel (compact, sits in top row beside KPI cards) =========== */
.its2-chart-panel {
	background: linear-gradient(135deg, #1e2a4a 0%, #2c3e67 50%, #3b5998 100%);
	border-radius: 16px;
	overflow: hidden;
	color: #fff;
	box-shadow: 0 8px 22px rgba(27,46,94,0.20);
	position: relative;
	display: flex;
	flex-direction: column;
}
.its2-chart-panel::before {
	content: "";
	position: absolute;
	right: -60px; top: -60px;
	width: 200px; height: 200px;
	background: radial-gradient(circle, rgba(255,255,255,0.18) 0%, transparent 70%);
	border-radius: 50%;
	pointer-events: none;
}
.its2-chart-panel::after {
	content: "";
	position: absolute;
	left: -40px; bottom: -40px;
	width: 180px; height: 180px;
	background: radial-gradient(circle, rgba(60,186,146,0.18) 0%, transparent 70%);
	border-radius: 50%;
	pointer-events: none;
}

.its2-chart-head {
	padding: 8px 12px 6px 12px;
	position: relative; z-index: 1;
	border-bottom: 1px solid rgba(255,255,255,0.08);
}
.its2-chart-title { display: flex; align-items: center; gap: 8px; }
.its2-chart-title-icon {
	width: 26px; height: 26px; border-radius: 7px;
	background: rgba(255,255,255,0.18);
	display: inline-flex; align-items: center; justify-content: center;
	font-size: 11px; backdrop-filter: blur(8px);
	border: 1px solid rgba(255,255,255,0.22);
}
.its2-chart-h {
	font-size: 11.5px; font-weight: 800;
	color: #fff; letter-spacing: 0.3px;
}
.its2-chart-sub {
	font-size: 9.5px; color: rgba(255,255,255,0.7);
	margin-top: 0; letter-spacing: 0.3px;
}

.its2-chart-body {
	padding: 4px 10px 8px 10px;
	flex: 1; display: grid;
	grid-template-columns: 1fr auto;
	gap: 8px;
	align-items: center;
	position: relative; z-index: 1;
}
.its2-chart-canvas {
	display: flex; align-items: center; justify-content: center;
}
.its2-chart-canvas #container {
	width: 100%; height: 150px; min-height: 150px;
}

/* Compact mini-legend - 3 stacked pills next to chart */
.its2-chart-legend {
	display: flex; flex-direction: column; gap: 5px;
	min-width: 110px;
}
.its2-legend-item {
	display: grid;
	grid-template-columns: 18px 1fr auto;
	gap: 3px 6px;
	align-items: center;
	padding: 5px 7px;
	background: rgba(255,255,255,0.08);
	border: 1px solid rgba(255,255,255,0.10);
	border-radius: 7px;
	transition: background 0.2s ease;
}
.its2-legend-item:hover { background: rgba(255,255,255,0.14); }
.its2-legend-dot {
	grid-row: 1 / span 2;
	width: 18px; height: 18px;
	border-radius: 5px;
	display: flex; align-items: center; justify-content: center;
	color: #fff; font-size: 8px;
	box-shadow: 0 2px 5px rgba(0,0,0,0.25);
}
.its2-legend-closed .its2-legend-dot { background: linear-gradient(135deg, #3cba92, #0ba360); }
.its2-legend-pendS  .its2-legend-dot { background: linear-gradient(135deg, #f45c43, #eb3349); }
.its2-legend-pendU  .its2-legend-dot { background: linear-gradient(135deg, #ffd166, #f08c00); }
.its2-legend-closed .its2-legend-dot::before { content: "\f00c"; font-family: FontAwesome; }
.its2-legend-pendS  .its2-legend-dot::before { content: "\f017"; font-family: FontAwesome; }
.its2-legend-pendU  .its2-legend-dot::before { content: "\f254"; font-family: FontAwesome; }

.its2-legend-info { display: flex; flex-direction: column; min-width: 0; }
.its2-legend-label {
	font-size: 9.5px; font-weight: 700;
	color: #fff; letter-spacing: 0.1px;
	white-space: nowrap; overflow: hidden; text-overflow: ellipsis;
}
.its2-legend-sub { display: none; }

.its2-legend-stat {
	text-align: right;
	display: flex; align-items: baseline; gap: 4px;
}
.its2-legend-num {
	font-size: 13px; font-weight: 800;
	color: #fff; line-height: 1;
}
.its2-legend-pct {
	font-size: 8.5px; font-weight: 800;
	color: rgba(255,255,255,0.7);
	letter-spacing: 0.4px;
}

@media (max-width: 1100px) {
	.its2-chart-body { grid-template-columns: 1fr 130px; }
	.its2-chart-canvas #container { height: 150px; min-height: 150px; }
}

/* =========== Filter Bar =========== */
.its2-filter {
	background: #ffffff;
	border-radius: 12px;
	padding: 10px 14px 4px 14px;
	margin-bottom: 12px;
	box-shadow: 0 4px 14px rgba(27,46,94,0.06);
	border: 1px solid rgba(230,236,244,0.8);
}
.its2-filter-head {
	display: flex; align-items: center; justify-content: space-between;
	margin-bottom: 8px; padding-bottom: 6px;
	border-bottom: 1px dashed #e1e7f0;
}
.its2-filter-head .its2-filter-title {
	font-size: 11.5px; font-weight: 700; color: #2c3e67;
	text-transform: uppercase; letter-spacing: 1.2px;
	display: flex; align-items: center; gap: 8px;
}
.its2-filter-head .its2-filter-title .its2-filter-icon {
	width: 24px; height: 24px; border-radius: 6px;
	background: linear-gradient(135deg, #6c7fd8, #3b5998);
	color: #fff;
	display: inline-flex; align-items: center; justify-content: center;
	font-size: 10px; box-shadow: 0 3px 8px rgba(108,127,216,0.30);
}
.its2-filter-badge {
	background: linear-gradient(135deg, #eef2ff, #dde5ff);
	color: #3b5998;
	padding: 4px 12px; border-radius: 14px;
	font-size: 11px; font-weight: 700; letter-spacing: 0.5px;
	border: 1px solid #c8d4f5;
}

.its2-filter { overflow: visible; }
.its2-filter .form-group { margin-bottom: 8px; }
/* stacked layout: label above input */
.its2-filter .its2-field { display: block; margin-bottom: 8px; }
.its2-filter .its2-field-label {
	display: block;
	font-size: 10px;
	font-weight: 700;
	color: #4b5a74;
	text-transform: uppercase;
	letter-spacing: 0.5px;
	margin-bottom: 3px;
}
.its2-filter .its2-field-label i { color: #6c7fd8; margin-right: 4px; }
.its2-filter .its2-field-input { display: block; width: 100%; position: relative; }
.its2-filter .its2-field-input .input-group.date { width: 100% !important; }

/* Premium native <select> styling — reliable, no plugin needed */
.its2-select {
	display: block;
	width: 100%;
	height: 30px;
	padding: 4px 28px 4px 10px;
	font-size: 12px;
	font-weight: 600;
	color: #2c3e67;
	background-color: #fafbfe;
	background-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='8' viewBox='0 0 12 8'%3E%3Cpath fill='%236c7fd8' d='M6 8L0 0h12z'/%3E%3C/svg%3E");
	background-repeat: no-repeat;
	background-position: right 12px center;
	background-size: 10px 7px;
	border: 1px solid #d9e0ed;
	border-radius: 8px;
	-webkit-appearance: none;
	-moz-appearance: none;
	appearance: none;
	cursor: pointer;
	transition: border 0.2s ease, box-shadow 0.2s ease, background 0.2s ease;
}
.its2-select:hover { border-color: #6c7fd8; background-color: #fff; }
.its2-select:focus {
	outline: none;
	border-color: #6c7fd8;
	background-color: #fff;
	box-shadow: 0 0 0 3px rgba(108,127,216,0.15);
}
.its2-select option { color: #2c3e67; padding: 6px 10px; }
.its2-select option:disabled { color: #a8b1c5; }
/* The outer selectivityId/selectivity-input wrapper is ALWAYS in the DOM
   (rendered by the directive's template). Style it so the field is visible
   even before the selectivity jQuery plugin initialises — this is the only
   way to keep the Raised By field visible while raisedByList loads async. */
.its2-filter .its2-field-input .selectivityId {
	display: block !important;
	width: 100% !important;
	min-height: 36px !important;
	height: auto !important;
	border: 1px solid #d9e0ed !important;
	background: #fafbfe !important;
	border-radius: 8px !important;
	padding: 0 !important;
	box-sizing: border-box !important;
	position: relative;
	cursor: pointer;
	transition: border 0.2s ease, box-shadow 0.2s ease;
}
.its2-filter .its2-field-input .selectivityId:hover {
	border-color: #6c7fd8 !important;
	background: #fff !important;
}
/* Once selectivity initialises, .selectivity-single-select is rendered as a
   child of .selectivityId. Strip its background/border/border-radius so it
   blends seamlessly with the outer styled wrapper. */
.its2-filter .its2-field-input .selectivity-single-select {
	background: transparent !important;
	border: none !important;
	border-radius: 0 !important;
	min-height: 34px !important;
	height: 34px !important;
	padding: 7px 30px 7px 12px !important;
	box-sizing: border-box !important;
}
.its2-filter .its2-field-input .selectivity-single-result-container {
	top: 9px !important; left: 12px !important; right: 30px !important;
}
.its2-filter .its2-field-input .selectivity-caret {
	top: 13px !important; right: 12px !important;
	color: #6c7fd8 !important;
}
/* When the plugin has NOT yet initialised, the inner content is the bare
   directive template: <input> + .selectivity-single-result-container > .selectivity-placeholder.
   Hide the bare input and give the placeholder placeholder-styling, so the
   outer styled box still reads as a clickable empty field. */
.its2-filter .its2-field-input .selectivityId > div > input.selectivity-single-select-input {
	display: none;
}
.its2-filter .its2-field-input .selectivity-placeholder {
	display: block;
	min-height: 22px;
	padding: 7px 12px;
	color: #8a94a8;
	font-size: 13px;
}
.its2-filter .its2-field-input .input-group.date { width: 100% !important; }
/* Dropdown popup z-index — keep above sticky table header (default is 1000000) */
.selectivity-dropdown,
.selectivity-backdrop { z-index: 9999999 !important; }

.its2-actions {
	text-align: center;
	padding: 4px 0 2px 0;
}
.its2-btn {
	border-radius: 8px !important;
	padding: 6px 16px !important;
	font-weight: 600 !important;
	letter-spacing: 0.3px;
	font-size: 11.5px !important;
	border: none !important;
	transition: all 0.25s ease;
	box-shadow: 0 3px 9px rgba(0,0,0,0.10);
	margin: 0 3px;
}
.its2-btn:hover {
	transform: translateY(-2px);
	box-shadow: 0 8px 18px rgba(0,0,0,0.18);
	filter: brightness(1.05);
}
.its2-btn i { margin-right: 6px; }
.its2-btn-success { background: linear-gradient(135deg, #11998e, #38ef7d) !important; color:#fff !important; }
.its2-btn-danger  { background: linear-gradient(135deg, #eb3349, #f45c43) !important; color:#fff !important; }
.its2-btn-excel   { background: linear-gradient(135deg, #7b4397, #dc2430) !important; color:#fff !important; }

/* =========== Data Table =========== */
.its2-table-panel {
	background: #ffffff;
	border-radius: 14px;
	box-shadow: 0 6px 20px rgba(27,46,94,0.08);
	border: 1px solid rgba(230,236,244,0.8);
	overflow: hidden;
}
.its2-table-top {
	padding: 12px 16px;
	background: linear-gradient(180deg, #fafbfe 0%, #f3f6fc 100%);
	border-bottom: 1px solid #e6ecf4;
}
.its2-table-wrap {
	overflow-x: hidden;
	overflow-y: auto;
	max-height: 560px;
	position: relative;
	width: 100%;
}
.its2-table-wrap table.dataTable {
	border-collapse: separate !important;
	border-spacing: 0;
	width: 100%;
	table-layout: fixed;            /* fit container, no horizontal scroll */
	font-size: 11.5px;
	border: 0 !important;
	margin: 0 !important;
}
.its2-table-wrap table.dataTable thead tr th {
	position: sticky;
	top: 0; z-index: 3;
	background: linear-gradient(180deg, #1e2a4a 0%, #2c3e67 100%) !important;
	color: #fff !important;
	font-weight: 600;
	font-size: 10.5px;
	text-transform: uppercase;
	letter-spacing: 0.4px;
	padding: 8px 8px !important;
	border: none !important;
	border-right: 1px solid rgba(255,255,255,0.06) !important;
	white-space: normal;
	overflow: hidden;
	text-overflow: ellipsis;
	vertical-align: middle;
}
.its2-table-wrap table.dataTable tbody tr td {
	padding: 7px 8px !important;
	font-size: 11.5px;
	border: none !important;
	border-bottom: 1px solid #eef2f8 !important;
	color: #2c3e67;
	vertical-align: middle !important;
	background: #fff;
	word-wrap: break-word;
	overflow-wrap: break-word;
	overflow: hidden;
	white-space: normal;
}
.its2-table-wrap table.dataTable tbody tr.even td { background: #ffffff; }
.its2-table-wrap table.dataTable tbody tr.odd td  { background: #fbfcfe; }
.its2-table-wrap table.dataTable tbody tr:hover td { background: #eef4ff !important; }

/* Per-column widths (sum = 100%) — fits within page; no horizontal scroll */
.its2-table-wrap table.dataTable col.col-tkt    { width: 11%; }
.its2-table-wrap table.dataTable col.col-status { width: 11%; }
.its2-table-wrap table.dataTable col.col-tat    { width: 6%; }
.its2-table-wrap table.dataTable col.col-date   { width: 6.5%; }
.its2-table-wrap table.dataTable col.col-time   { width: 5%; }
.its2-table-wrap table.dataTable col.col-mod    { width: 6%; }
.its2-table-wrap table.dataTable col.col-issue  { width: 8.5%; }
.its2-table-wrap table.dataTable col.col-subj   { width: 11%; }
.its2-table-wrap table.dataTable col.col-desc   { width: 4.5%; }
.its2-table-wrap table.dataTable col.col-raisedby { width: 8.5%; }
.its2-table-wrap table.dataTable col.col-assigned { width: 9.5%; }
.its2-table-wrap table.dataTable col.col-rem    { width: 4.5%; }
.its2-table-wrap table.dataTable col.col-act    { width: 8%; }

/* Status chips */
.its2-chip {
	display: inline-block;
	padding: 3px 10px;
	border-radius: 12px;
	font-size: 10px;
	font-weight: 700;
	text-transform: uppercase;
	letter-spacing: 0.3px;
	line-height: 1.35;
	max-width: 100%;
	white-space: normal;        /* allow wrap so long statuses don't clip */
	word-break: keep-all;
	text-align: center;
	border: 1px solid transparent;
}
.its2-chip-Open           { background: linear-gradient(135deg,#e0f2ff,#cce5ff); color: #0c5aa6; border-color:#b6d9f6; }
.its2-chip-ReOpened       { background: linear-gradient(135deg,#fff3e0,#ffe8c7); color: #b0621e; border-color:#f5d4a3; }
.its2-chip-Closed         { background: linear-gradient(135deg,#dcf7e5,#c8f0d3); color: #167934; border-color:#b7e0c2; }
.its2-chip-AutoClosed     { background: linear-gradient(135deg,#f0e3fe,#e2ccff); color: #6929c4; border-color:#d5bff9; }
.its2-chip-WorkInProgress { background: linear-gradient(135deg,#fff8dc,#fdeba1); color: #8d6200; border-color:#f0df9a; }
.its2-chip-Waiting        { background: linear-gradient(135deg,#ffe4e4,#ffcbcb); color: #b0221e; border-color:#f3c1c1; }
.its2-chip-default        { background: linear-gradient(135deg,#eef2f8,#dde4ef); color: #4b5a74; border-color:#d9e0ed; }
.its2-chip-WaitingClarification { background: linear-gradient(135deg,#e3f2fd,#bbdefb); color: #0d47a1; border-color:#90caf9; }

span.its2-chip.its2-chip-WaitingClarification {
    background: linear-gradient(135deg, #fff3e0, #ffe0b2) !important;
    color: #e65100 !important;
    border-color: #ffe082 !important;
}

/* Ticket link */
.its2-tnum {
	color: #3b5998;
	font-weight: 700;
	text-decoration: none;
	cursor: pointer;
	letter-spacing: 0.2px;
	display: inline-flex; align-items: center; gap: 5px;
	white-space: nowrap;
}
.its2-tnum:hover { color: #1e2a4a; text-decoration: underline; }
.its2-tnum i { font-size: 10px; opacity: 0.6; }

/* TAT chip */
.its2-tat {
	display: inline-block;
	padding: 3px 9px;
	border-radius: 8px;
	background: linear-gradient(135deg,#f3f6fb,#e6ecf8);
	color: #2c3e67;
	font-weight: 600;
	font-size: 11px;
	border: 1px solid #dde4ef;
}

/* Action buttons */
.its2-act {
	width: 28px; height: 28px;
	display: inline-flex; align-items: center; justify-content: center;
	border-radius: 7px;
	margin: 0 2px;
	cursor: pointer;
	transition: all 0.2s ease;
	border: none; background: transparent;
	font-size: 13px;
}
.its2-act:hover { transform: scale(1.15); }
.its2-act.edit   { color: #11998e; background: #e5f8f2; }
.its2-act.edit:hover   { background: #c5ecde; }
.its2-act.del    { color: #eb3349; background: #fde7e7; }
.its2-act.del:hover    { background: #f9cece; }
.its2-act.locked {
	color: #8a94a8;
	background: #eef2f8;
	cursor: not-allowed;
	border: 1px dashed #c5cee0;
}
.its2-act.locked:hover {
	background: #eef2f8;
	transform: none;
}
.its2-act.info   {
	background: linear-gradient(135deg, #11cdef, #1171ef);
	color: #fff !important;
	border-radius: 50%;
	width: 26px; height: 26px;
	box-shadow: 0 3px 8px rgba(17,113,239,0.35);
}
.its2-act.info:hover { box-shadow: 0 5px 12px rgba(17,113,239,0.5); }

.its2-act.remarks {
	background: linear-gradient(135deg, #f7971e, #ff5858);
	color: #fff !important;
	border-radius: 50%;
	width: 26px; height: 26px;
	box-shadow: 0 3px 8px rgba(247,151,30,0.35);
}
.its2-act.remarks:hover { box-shadow: 0 5px 12px rgba(247,151,30,0.5); }
.its2-act.remarks[disabled],
.its2-act.remarks:disabled {
	background: #cdd6e4;
	box-shadow: none;
	cursor: not-allowed;
	opacity: 0.55;
}

/* (sticky-col positioning removed — table now fits container width) */

/* Empty state */
.its2-empty {
	text-align: center;
	padding: 60px 20px;
	color: #8a94a8;
}
.its2-empty i {
	font-size: 48px;
	display: block;
	margin-bottom: 12px;
	color: #c5cee0;
	opacity: 0.6;
}
.its2-empty-title { font-size: 14px; font-weight: 600; color: #6b7895; margin-bottom: 4px; }
.its2-empty-sub   { font-size: 12px; color: #9aa5bc; }

/* Description popup width */
.ngdialog.ngdialog-theme-default .ngdialog-content { width: 960px; max-width: 94%; padding: 0 !important; }
.ngdialog.ngdialog-theme-default.ngdialog-closing .ngdialog-content { animation-duration: 0.25s; }

/* Pulse animation for pending badges */
@keyframes itsPulse {
	0%,100% { transform: scale(1); }
	50%     { transform: scale(1.06); }
}
.its2-kpi.c-pends .its2-kpi-icon,
.its2-kpi.c-pendu .its2-kpi-icon {
	animation: itsPulse 2.4s ease-in-out infinite;
}

/* Loading fade-in */
@keyframes itsFadeIn {
	from { opacity: 0; transform: translateY(6px); }
	to   { opacity: 1; transform: translateY(0); }
}
.its2-kpi, .its2-filter, .its2-table-panel { animation: itsFadeIn 0.35s ease; }

/* Raised By & Module badges in table */
.its2-module {
	display: inline-block;
	padding: 2px 9px;
	border-radius: 8px;
	background: #f3f6fb;
	color: #3b5998;
	font-weight: 600;
	font-size: 11px;
	border: 1px solid #dde4ef;
}

/* Remarks cell - clamp height and make it scroll on hover */
.its2-remarks {
	display: block;
	max-width: 340px;
	max-height: 66px;
	overflow: hidden;
	text-overflow: ellipsis;
	white-space: normal;
	font-size: 11.5px;
	line-height: 1.5;
	color: #4b5a74;
	position: relative;
	transition: max-height 0.2s ease;
	padding-right: 4px;
}
.its2-remarks::after {
	content: "";
	position: absolute;
	left: 0; right: 0; bottom: 0;
	height: 20px;
	background: linear-gradient(to bottom, transparent, #ffffff 85%);
	pointer-events: none;
	transition: opacity 0.2s ease;
}
.its2-table-wrap table.dataTable tbody tr.odd .its2-remarks::after {
	background: linear-gradient(to bottom, transparent, #fbfcfe 85%);
}
.its2-table-wrap table.dataTable tbody tr:hover .its2-remarks {
	max-height: 180px;
	overflow-y: auto;
}
.its2-table-wrap table.dataTable tbody tr:hover .its2-remarks::after {
	opacity: 0;
}
/* make remarks lines readable */
.its2-remarks br + br { display: none; }
</style>

<div class="breadcrumb-wrapper ng-scope its2-wrap"
	st-persist="itSupportTable" st-table="displayedCollection" st-safe-src="rowCollection">

	<!-- =========== HERO =========== -->
	<div class="its2-hero">
		<div class="its2-hero-inner">
			<div class="its2-hero-title">
				<div class="its2-hero-icon"><i class="fa fa-life-ring"></i></div>
				<div>
					<h2>IT Support Desk</h2>
					<p>Raise, track and resolve IT tickets across the organization.</p>
				</div>
			</div>
			<div class="its2-crumb">
				<i class="fa fa-th-large"></i> Master <i class="fa fa-angle-right"></i>
				User <i class="fa fa-angle-right"></i> IT Support
			</div>
		</div>
	</div>

	<!-- =========== TOP ROW: CHART + KPI CARDS =========== -->
	<div class="its2-top-row">

	<!-- =========== CHART PANEL (left) =========== -->
	<div class="its2-chart-panel">
		<div class="its2-chart-head">
			<div class="its2-chart-title">
				<div class="its2-chart-title-icon"><i class="fa fa-bullseye"></i></div>
				<div>
					<div class="its2-chart-h">Activity Rings</div>
					<div class="its2-chart-sub">Live ticket distribution</div>
				</div>
			</div>
		</div>
		<div class="its2-chart-body">
			<div class="its2-chart-canvas">
				<div id="container"></div>
			</div>
			<div class="its2-chart-legend">
				<div class="its2-legend-item its2-legend-closed">
					<div class="its2-legend-dot"></div>
					<div class="its2-legend-info">
						<div class="its2-legend-label">Closed</div>
						<div class="its2-legend-sub">Resolved</div>
					</div>
					<div class="its2-legend-stat">
						<div class="its2-legend-num">{{chartClosed || 0}}</div>
						<div class="its2-legend-pct">{{chartClosedPct || 0}}%</div>
					</div>
				</div>
				<div class="its2-legend-item its2-legend-pendS">
					<div class="its2-legend-dot"></div>
					<div class="its2-legend-info">
						<div class="its2-legend-label">Pending Support</div>
						<div class="its2-legend-sub">Awaiting team</div>
					</div>
					<div class="its2-legend-stat">
						<div class="its2-legend-num">{{chartPendS || 0}}</div>
						<div class="its2-legend-pct">{{chartPendSPct || 0}}%</div>
					</div>
				</div>
				<div class="its2-legend-item its2-legend-pendU">
					<div class="its2-legend-dot"></div>
					<div class="its2-legend-info">
						<div class="its2-legend-label">Pending Users</div>
						<div class="its2-legend-sub">Awaiting users</div>
					</div>
					<div class="its2-legend-stat">
						<div class="its2-legend-num">{{chartPendU || 0}}</div>
						<div class="its2-legend-pct">{{chartPendUPct || 0}}%</div>
					</div>
				</div>
			</div>
		</div>
	</div>

	<!-- =========== KPI CARDS =========== -->
	<div class="its2-kpi-grid">

		<div class="its2-kpi c-assigned" ng-class="{active: activeFilter=='Assigned'}"
			ng-click="filterByDashboard('Assigned')" title="Filter by Assigned">
			<div class="its2-kpi-head">
				<div class="its2-kpi-icon"><i class="fa fa-tasks" aria-hidden="true"></i></div>
				<div class="its2-kpi-label">Assigned</div>
			</div>
			<div>
				<div class="its2-kpi-count">{{assignedListCount || 0}}</div>
				<div class="its2-kpi-title">Tickets assigned to team</div>
			</div>
		</div>

		<div class="its2-kpi c-open" ng-class="{active: activeFilter=='Open'}"
			ng-click="filterByDashboard('Open')" title="Filter by Open">
			<div class="its2-kpi-head">
				<div class="its2-kpi-icon"><i class="fa fa-folder-open"></i></div>
				<div class="its2-kpi-label">Open</div>
			</div>
			<div>
				<div class="its2-kpi-count">{{agendaListCount || 0}}</div>
				<div class="its2-kpi-title">Open tickets</div>
			</div>
		</div>

		<div class="its2-kpi c-closed" ng-class="{active: activeFilter=='Closed'}"
			ng-click="filterByDashboard('Closed')" title="Filter by Closed">
			<div class="its2-kpi-head">
				<div class="its2-kpi-icon"><i class="fa fa-check-circle"></i></div>
				<div class="its2-kpi-label">Closed</div>
			</div>
			<div>
				<div class="its2-kpi-count">{{closedListCount || 0}}</div>
				<div class="its2-kpi-title">Resolved &amp; closed</div>
			</div>
		</div>

		<div class="its2-kpi c-pends" ng-class="{active: activeFilter=='PendingSupport'}"
			ng-click="filterByDashboard('PendingSupport')" title="Filter by Pending Support">
			<div class="its2-kpi-head">
				<div class="its2-kpi-icon"><i class="fa fa-clock-o"></i></div>
				<div class="its2-kpi-label">Support</div>
			</div>
			<div>
				<div class="its2-kpi-count">{{pendingListCount || 0}}</div>
				<div class="its2-kpi-title">Pending with support</div>
			</div>
		</div>

		<div class="its2-kpi c-pendu" ng-class="{active: activeFilter=='PendingUser'}"
			ng-click="filterByDashboard('PendingUser')" title="Filter by Pending User">
			<div class="its2-kpi-head">
				<div class="its2-kpi-icon"><i class="fa fa-bell" aria-hidden="true"></i></div>
				<div class="its2-kpi-label">User</div>
			</div>
			<div>
				<div class="its2-kpi-count">{{pendingWithUserListCount || 0}}</div>
				<div class="its2-kpi-title">Pending with users</div>
			</div>
		</div>

		<div class="its2-kpi c-total" ng-class="{active: activeFilter=='Total'}"
			ng-click="filterByDashboard('Total')" title="View All Tickets">
			<div class="its2-kpi-head">
				<div class="its2-kpi-icon"><i class="fa fa-ticket"></i></div>
				<div class="its2-kpi-label">Total</div>
			</div>
			<div>
				<div class="its2-kpi-count">{{completedListCount || 0}}</div>
				<div class="its2-kpi-title">All tickets</div>
			</div>
		</div>
		</div>  <!-- /its2-kpi-grid -->
	</div>  <!-- /its2-top-row -->

	<!-- =========== FILTER =========== -->
	<div class="its2-filter">
		<div class="its2-filter-head">
			<div class="its2-filter-title">
				<div class="its2-filter-icon"><i class="fa fa-sliders"></i></div>
				Filter Tickets
			</div>
			<div class="its2-filter-badge" ng-show="activeFilter">
				<i class="fa fa-check-circle"></i> {{activeFilter}} filter active
			</div>
		</div>

		<form name="userLogForm" method="post" novalidate>
			<div class="row">
				<div class="col-md-3 col-sm-6">
					<div class="its2-field">
						<label class="its2-field-label"><i class="fa fa-calendar-o"></i> From Date</label>
						<div class="its2-field-input">
							<div class="input-group input-append date" id="fromDate">
								<ng-bs3-datepicker data-ng-model="itSupport.fromDate" date-format="DD/MM/YYYY "
									name="fromDate" id="fromDate" friendly-name="From Date" />
							</div>
						</div>
					</div>
				</div>
				<div class="col-md-3 col-sm-6">
					<div class="its2-field">
						<label class="its2-field-label"><i class="fa fa-calendar"></i> To Date</label>
						<div class="its2-field-input">
							<div class="input-group input-append date" id="toDate">
								<ng-bs3-datepicker data-ng-model="itSupport.toDate" date-format="DD/MM/YYYY "
									name="toDate" id="toDate" friendly-name="To Date" />
							</div>
						</div>
					</div>
				</div>
				<div class="col-md-3 col-sm-6">
					<div class="its2-field">
						<label class="its2-field-label"><i class="fa fa-flag"></i> Status</label>
						<div class="its2-field-input">
							<select class="its2-select"
									ng-model="itSupport.status"
									ng-if="userId != 'M001' && userId != 'M022'"
									ng-options="opt.id as opt.text for opt in statusList">
								<option value="">All Statuses</option>
							</select>
							<select class="its2-select"
									ng-model="itSupport.status"
									ng-if="userId == 'M001' || userId == 'M022'"
									ng-options="opt.id as opt.text for opt in adminStatusList">
								<option value="">All Statuses</option>
							</select>
						</div>
					</div>
				</div>
				<div class="col-md-3 col-sm-6">
					<div class="its2-field">
						<label class="its2-field-label"><i class="fa fa-user"></i> Raised By</label>
						<div class="its2-field-input">
							<select class="its2-select"
									ng-model="itSupport.raisedBy"
									ng-options="emp.id as (emp.id + ' - ' + emp.text) for emp in raisedByList">
								<option value="">All Users</option>
							</select>
						</div>
					</div>
				</div>
			</div>

			<div class="its2-actions">
				<button class="btn its2-btn its2-btn-success" type="button" ng-click="search()">
					<i class="fa fa-search"></i>Search
				</button>
				<button class="btn its2-btn its2-btn-danger" type="button" ng-click="resetData()">
					<i class="fa fa-refresh"></i>Reset
				</button>
				<button class="btn its2-btn its2-btn-excel" type="button" data-ng-click="exportExcel11()">
					<i class="fa fa-file-excel-o" id="exExport"></i>Export Excel
				</button>
				<div class="excel"></div>
			</div>
		</form>
	</div>

	<!-- =========== DATA TABLE =========== -->
	<div class="its2-table-panel panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">

		<div class="its2-table-top">
			<%@include file="/views/layout/panel-header.jsp"%>
		</div>

		<div class="its2-table-wrap">
			<table id="dt_basic" cellspacing="0" cellpadding="0"
				class="table table-striped table-hover dataTable no-footer">
				<colgroup>
					<col class="col-tkt">
					<col class="col-status">
					<col class="col-tat">
					<col class="col-date">
					<col class="col-time" ng-if="userId == 'M001'">
					<col class="col-mod">
					<col class="col-issue">
					<col class="col-subj">
					<col class="col-desc">
					<col class="col-raisedby">
					<col class="col-assigned">
					<col class="col-rem">
					<col class="col-act">
				</colgroup>
				<thead class="dataTables-Main-Head">
					<tr>
						<th class="sorting" st-sort="ticketNumber">TKT No</th>
						<th class="sorting" st-sort="status">Status</th>
						<th class="sorting" st-sort="turnaroundTime">TAT</th>
						<th class="sorting" st-sort="requestDate">Date</th>
						<th class="sorting" st-sort="timeTakenDays" ng-if="userId == 'M001'">Time Taken</th>
						<th class="sorting" st-sort="moduleName">Module</th>
						<th class="sorting" st-sort="issueType">Issue / Type</th>
						<th class="sorting" st-sort="subject">Subject</th>
						<th style="text-align:center;">Desc</th>
						<th class="sorting" st-sort="raisedBy">Raised By</th>
						<th class="sorting" st-sort="assignedTo">Assigned (Super / Support)</th>
						<th st-sort="remarks" style="text-align:center;">Remarks</th>
						<security:authorize access="hasRole('${form_code}_${modify}')">
							<th style="text-align:center;">Action</th>
						</security:authorize>
					</tr>
				</thead>

				<tbody class="dataTables-Main-Body">
					<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
						ng-repeat="supportItem in displayedCollection">
						<td>
							<a ng-href="{{viewHref(supportItem.supportId)}}"
								target="_blank" rel="noopener"
								class="its2-tnum"
								title="Open ticket in new tab">
								<i class="fa fa-external-link"></i>
								<span>{{supportItem.ticketNumber}}</span>
							</a>
						</td>
						<td>
							<span class="its2-chip"
								ng-class="{
									'its2-chip-Open': supportItem.status === 'Open',
									'its2-chip-ReOpened': supportItem.status === 'ReOpened',
									'its2-chip-Closed': supportItem.status === 'Closed',
									'its2-chip-AutoClosed': supportItem.status === 'Auto Closed',
									'its2-chip-WorkInProgress': supportItem.status === 'Work InProgress' || supportItem.status === 'Preliminary Analysis' || supportItem.status === 'Deployed' || supportItem.status === 'Approved',
									'its2-chip-WaitingClarification': supportItem.status && (supportItem.status.toUpperCase() === 'WAITING FOR CLARIFICATION' || supportItem.status.toLowerCase().indexOf('clarification') !== -1),
									'its2-chip-Waiting': supportItem.status && supportItem.status.indexOf('Waiting') === 0 && supportItem.status !== 'WAITING FOR CLARIFICATION',
									'its2-chip-default': !supportItem.status
								}">
								{{supportItem.status}}
							</span>
						</td>
						<td>
							<span class="its2-tat"><i class="fa fa-clock-o" style="margin-right:3px;"></i>{{supportItem.turnaroundTime}}</span>
						</td>
						<td>{{supportItem.requestDate}}</td>
						<td ng-if="userId == 'M001'">
	<a href="javascript:void(0)" ng-show="supportItem.timeTakenDays || supportItem.timeTakenHours" ng-click="viewWorklog(supportItem)" style="color:#185fa5;text-decoration:underline;cursor:pointer;font-weight:600;">
		{{(supportItem.timeTakenDays||0) + 'd ' + (supportItem.timeTakenHours||0) + 'h'}}
	</a>
	<span ng-show="!(supportItem.timeTakenDays || supportItem.timeTakenHours)">-</span>
</td>
						<td><span class="its2-module">{{supportItem.moduleName}}</span></td>
						<td>
							<div style="font-weight:600;">{{supportItem.issueType}}</div>
							<div style="font-size:10px; color:#8a94a8; margin-top:2px;">{{supportItem.modeofReq}}</div>
						</td>
						<td title="{{supportItem.subject}}">{{supportItem.subject}}</td>
						<td style="text-align: center;">
							<button class="its2-act info"
								ng-click="DiscriptionDetails(supportItem.supportId)"
								data-toggle="tooltip" data-original-title="Description" tooltip>
								<i class="fa fa-info"></i>
							</button>
						</td>
						<td title="{{supportItem.raisedBy}}">{{supportItem.raisedBy}}</td>
						<td>
							<div title="Super: {{supportItem.assignedTo}}">{{supportItem.assignedTo}}</div>
							<div style="font-size:10px; color:#8a94a8; margin-top:2px;"
								title="Support: {{supportItem.wfucAssignPerson}}">
								{{supportItem.wfucAssignPerson}}
							</div>
						</td>
						<td style="text-align: center; vertical-align:middle;">
							<button class="its2-act remarks"
									ng-click="showRemarks(supportItem)"
									ng-disabled="!supportItem.remarks"
									data-toggle="tooltip" data-original-title="View Remarks" tooltip>
								<i class="fa fa-comments"></i>
							</button>
						</td>
						<security:authorize access="hasRole('${form_code}_${modify}')">
							<td class="td-actions text-center" style="white-space:nowrap;">
								<security:authorize access="hasRole('${form_code}_${modify}')">
									<!-- Edit pencil — shown when ticket is NOT closed -->
									<span class="its2-act edit"
										ng-if="supportItem.status !== 'Closed' && supportItem.status !== 'Auto Closed'"
										data-toggle="tooltip" title="Edit"
										data-ng-click="editRow(supportItem.supportId)">
										<i class="fa fa-pencil"></i>
									</span>
									<!-- Closed lock — replaces the pencil for Closed / Auto Closed tickets -->
									<span class="its2-act locked"
										ng-if="supportItem.status === 'Closed' || supportItem.status === 'Auto Closed'"
										data-toggle="tooltip"
										title="Ticket {{supportItem.status}} — editing disabled">
										<i class="fa fa-lock"></i>
									</span>
								</security:authorize>
								<security:authorize access="hasRole('${form_code}_${delete}')">
									<span class="its2-act del"
										data-toggle="tooltip" title="Delete"
										ng-if="(userId == 'M001'|| userId == 'E108'|| userId == 'E046' || userId == 'M022')"
										data-ng-click="deleteRow(supportItem.supportId)">
										<i class="fa fa-trash-o"></i>
									</span>
								</security:authorize>
							</td>
						</security:authorize>
					</tr>
					<tr ng-if="!displayedCollection || displayedCollection.length == 0">
						<td colspan="12">
							<div class="its2-empty">
								<i class="fa fa-inbox"></i>
								<div class="its2-empty-title">No tickets found</div>
								<div class="its2-empty-sub">Try adjusting your filters or reset to view all tickets.</div>
							</div>
						</td>
					</tr>
				</tbody>
			</table>
		</div>

		<footer class="panel-footer panel-footer-list its2-footer">
			<div class="row">
				<div class="col-sm-12 col-md-1 col-md-offset-4 padding-right-0">
					<select class="pagination-bottom-select input-sm form-control inline v-middle"
							ng-model="itemsByPage" convert-to-number>
						<option value="50">50</option>
						<option value="100">100</option>
						<option value="150">150</option>
						<option value="300">300</option>
						<option value="500">500</option>
						<option value="999999">All</option>
					</select>
				</div>
				<div class="col-sm-12 col-md-7">
					<div st-items-by-page="itemsByPage" st-pagination="" st-template="pagination.custom"></div>
				</div>
			</div>
		</footer>
	</div>
</div>

<!-- =========== DESCRIPTION POPUP (premium) =========== -->
<script type="text/ng-template" id="description">
	<div style="background:#fff; border-radius:16px; overflow:hidden; box-shadow:0 20px 60px rgba(0,0,0,0.25);">
		<div style="background:linear-gradient(135deg,#1e2a4a 0%,#2c3e67 50%,#3b5998 100%); color:#fff; padding:18px 24px; display:flex; align-items:center; justify-content:space-between; position:relative; overflow:hidden;">
			<div style="position:absolute; right:-30px; top:-30px; width:150px; height:150px; background:radial-gradient(circle,rgba(255,255,255,0.15) 0%,transparent 70%); border-radius:50%;"></div>
			<div style="display:flex; align-items:center; gap:14px; position:relative; z-index:2;">
				<div style="width:44px; height:44px; border-radius:12px; background:rgba(255,255,255,0.18); display:flex; align-items:center; justify-content:center; font-size:18px; backdrop-filter:blur(8px);">
					<i class="fa fa-file-text-o"></i>
				</div>
				<div>
					<div style="font-size:16px; font-weight:700; letter-spacing:0.4px;">Ticket Description</div>
					<div style="font-size:12px; opacity:0.8; margin-top:2px;">Full description of the selected ticket</div>
				</div>
			</div>
			<button type="button" ng-click="closeDialog()"
					style="background:rgba(255,255,255,0.15); border:none; color:#fff; width:36px; height:36px; border-radius:50%; cursor:pointer; font-size:14px; position:relative; z-index:2; transition:all 0.2s;"
					onmouseover="this.style.background='rgba(255,255,255,0.3)'; this.style.transform='rotate(90deg)';"
					onmouseout="this.style.background='rgba(255,255,255,0.15)'; this.style.transform='rotate(0deg)';">
				<i class="fa fa-times"></i>
			</button>
		</div>

		<div style="padding:24px; max-height:62vh; overflow:auto; background:linear-gradient(180deg,#f8fafc 0%,#f3f6fc 100%);">
			<div style="background:#ffffff; border:1px solid #e6ecf4; border-left:5px solid #1171ef; border-radius:10px; padding:20px 24px; color:#2c3e67; font-size:13.5px; line-height:1.7; min-height:120px; box-shadow:0 4px 14px rgba(27,46,94,0.05);"
				ng-bind-html="popupDescription">
			</div>
			<div ng-if="!popupDescription" style="text-align:center; color:#8a94a8; padding:40px 0;">
				<i class="fa fa-file-o" style="font-size:32px; display:block; margin-bottom:10px; opacity:0.4;"></i>
				No description available for this ticket.
			</div>
		</div>

		<div style="padding:16px 24px; background:#fff; border-top:1px solid #eef2f8; text-align:right;">
			<button class="btn its2-btn its2-btn-danger" ng-click="closeDialog()">
				<i class="fa fa-close"></i>Close
			</button>
		</div>
	</div>
</script>

<!-- =========== REMARKS POPUP =========== -->
<script type="text/ng-template" id="remarks">
	<div style="background:#fff; border-radius:16px; overflow:hidden; box-shadow:0 20px 60px rgba(0,0,0,0.25);">
		<div style="background:linear-gradient(135deg,#f7971e 0%,#ff5858 100%); color:#fff; padding:18px 24px; display:flex; align-items:center; justify-content:space-between; position:relative; overflow:hidden;">
			<div style="position:absolute; right:-30px; top:-30px; width:150px; height:150px; background:radial-gradient(circle,rgba(255,255,255,0.18) 0%,transparent 70%); border-radius:50%;"></div>
			<div style="display:flex; align-items:center; gap:14px; position:relative; z-index:2;">
				<div style="width:44px; height:44px; border-radius:12px; background:rgba(255,255,255,0.22); display:flex; align-items:center; justify-content:center; font-size:18px; backdrop-filter:blur(8px);">
					<i class="fa fa-comments"></i>
				</div>
				<div>
					<div style="font-size:16px; font-weight:700; letter-spacing:0.4px;">Ticket Remarks</div>
					<div style="font-size:12px; opacity:0.92; margin-top:2px;">
						<span ng-if="popupRemarksTicket">Ticket &#35;{{popupRemarksTicket}} &middot; </span>Full remarks history
					</div>
				</div>
			</div>
			<button type="button" ng-click="closeDialog()"
					style="background:rgba(255,255,255,0.18); border:none; color:#fff; width:36px; height:36px; border-radius:50%; cursor:pointer; font-size:14px; position:relative; z-index:2; transition:all 0.2s;"
					onmouseover="this.style.background='rgba(255,255,255,0.32)'; this.style.transform='rotate(90deg)';"
					onmouseout="this.style.background='rgba(255,255,255,0.18)'; this.style.transform='rotate(0deg)';">
				<i class="fa fa-times"></i>
			</button>
		</div>

		<div style="padding:24px; max-height:62vh; overflow:auto; background:linear-gradient(180deg,#fffbf5 0%,#fff5e6 100%);">
			<div style="background:#ffffff; border:1px solid #f5d4a3; border-left:5px solid #f7971e; border-radius:10px; padding:18px 22px; color:#2c3e67; font-size:13px; line-height:1.75; min-height:120px; box-shadow:0 4px 14px rgba(247,151,30,0.08); white-space:pre-wrap; word-break:break-word;"
				ng-bind-html="popupRemarks">
			</div>
			<div ng-if="!popupRemarks" style="text-align:center; color:#a8b1c5; padding:40px 0;">
				<i class="fa fa-comment-o" style="font-size:32px; display:block; margin-bottom:10px; opacity:0.4;"></i>
				No remarks available for this ticket.
			</div>
		</div>

		<div style="padding:16px 24px; background:#fff; border-top:1px solid #eef2f8; text-align:right;">
			<button class="btn its2-btn its2-btn-danger" ng-click="closeDialog()">
				<i class="fa fa-close"></i>Close
			</button>
		</div>
	</div>
</script>
<div class="access-modal-overlay" ng-if="showWorklogView" style="position: fixed; top: 0; left: 0; width: 100%; height: 100%; background: rgba(0,0,0,0.6); z-index: 9999; display: flex; align-items: center; justify-content: center;">
<div class="access-modal-content worklog-modal" style="width: 1050px; background: #fff; padding: 25px; border-radius: 12px; box-shadow: 0 10px 40px rgba(0,0,0,0.35);">
        <div class="modal-title-custom" style="border-bottom: 1px solid #eee; padding-bottom: 10px; margin-bottom: 15px;">
            <h3 style="margin: 0; color: #2c3e67; font-weight:700;"><i class="fa fa-list" style="color:#6c7fd8;"></i> Time Sheet - {{worklogViewTicket}}</h3>
        </div>
        <div class="wl-body">
            <table class="table table-striped table-bordered" style="margin-bottom:0; font-size:12px;">
                <thead style="background: #f4f4f4;">
                   <tr>
                        <th style="width:50px; text-align:center;">Sr</th>
                        <th style="width:180px;">Date</th>
                        <th style="width:250px;">Developer</th>
                        <th>Task Description</th>
                        <th style="width:90px; text-align:center;">Days</th>
                        <th style="width:90px; text-align:center;">Hours</th>
                    </tr>
                </thead>
                <tbody>
                    <tr ng-repeat="row in worklogViewRows">
                        <td style="text-align:center;">{{row.srNo}}</td>
                        <td>{{row.workDate}}</td>
                        <td>{{row.developerName}}</td>
                        <td>{{row.taskDescription}}</td>
                        <td style="text-align:center;">{{row.workDays}}</td>
                        <td style="text-align:center;">{{row.workHours}}</td>
                    </tr>
                    <tr ng-if="!worklogViewRows || worklogViewRows.length == 0">
                        <td colspan="6" style="text-align: center; color: red; padding:15px;">No Time Sheet records found.</td>
                    </tr>
                </tbody>
                <tfoot>
                    <tr style="font-weight: bold; background: #fafafa;">
                        <td colspan="4" style="text-align: right;">Total:</td>
                        <td style="text-align:center; color: #185fa5;">{{worklogViewTotalDays()}}</td>
                        <td style="text-align:center; color: #185fa5;">{{worklogViewTotalHours()}}</td>
                    </tr>
                </tfoot>
            </table>
        </div>
        <div style="text-align: right; margin-top: 15px; border-top: 1px solid #eee; padding-top: 15px;">
            <button class="btn its2-btn its2-btn-danger" type="button" ng-click="closeWorklogView()"><i class="fa fa-close"></i> Close</button>
        </div>
    </div>
</div>
