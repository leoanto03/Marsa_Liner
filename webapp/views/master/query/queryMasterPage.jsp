
<style>
/* ── Layout ─────────────────────────────────────────── */
.qe-wrap          { display:flex; flex-direction:column; gap:8px; }
.qe-editor-block  { position:relative; }

/* SQL textarea */
#qeSqlTextarea {
  font-family: "Consolas","Courier New",monospace;
  font-size: 13px;
  resize: vertical;
  width: 100%;
  border: 1px solid #ccc;
  border-radius: 4px;
  padding: 8px;
  box-sizing: border-box;
  background: #1e1e1e;
  color: #d4d4d4;
  min-height: 120px;
}
#qeSqlTextarea::placeholder { color:#888; }

/* Toolbars */
.qe-toolbar {
  display:flex; flex-wrap:wrap; align-items:center; gap:6px;
  background:#f5f5f5; border:1px solid #ddd; border-radius:4px;
  padding:6px 10px;
}
.qe-toolbar .btn { font-size:12px; padding:3px 10px; }

/* Status bar */
.qe-status {
  display:flex; gap:16px; align-items:center; flex-wrap:wrap;
  font-size:12px; color:#555; padding:4px 8px;
  background:#fafafa; border:1px solid #e8e8e8; border-radius:4px;
}
.qe-status .qe-badge {
  background:#337ab7; color:#fff;
  border-radius:10px; padding:1px 8px; font-size:11px;
}
.qe-status .qe-badge-affected { background:#e67e22; }
.qe-status .qe-time { color:#888; }
.qe-status .qe-msg  { color:#2c7a2c; }
.qe-status .qe-msg-error { color:#c0392b; font-weight:600; }

/* Results section */
#qeResultsSection { position:relative; }
.qe-results-toolbar {
  display:flex; flex-wrap:wrap; gap:6px; align-items:center;
  padding:5px 8px; background:#f0f4f8;
  border:1px solid #ddd; border-radius:4px 4px 0 0;
}
.qe-results-toolbar .btn { font-size:12px; padding:3px 9px; }

div#jqgrid {
  overflow-x: auto;
  width: 100% !important;
  margin: 0;
  display: block;
}
div#jqgrid .ui-jqgrid {
  width: 100% !important;
}
#qeResultsSection {
  width: 100%;
}
.qe-wrap {
  width: 100%;
}

/* Fullscreen */
.qe-fullscreen {
  position: fixed !important;
  top:0; left:0; right:0; bottom:0;
  z-index: 9990;
  background:#fff;
  padding: 10px;
  box-sizing: border-box;
  overflow:auto;
}
.qe-fullscreen .qe-results-toolbar { border-radius:4px; }

/* History dropdown */
.qe-history-wrap { position:relative; display:inline-block; }
.qe-history-menu {
  display:none; position:absolute; top:100%; left:0;
  z-index:9000; background:#fff; border:1px solid #ccc;
  border-radius:4px; min-width:480px; max-height:260px;
  overflow-y:auto; box-shadow:0 4px 12px rgba(0,0,0,.15);
}
.qe-history-menu li {
  list-style:none; padding:6px 12px; cursor:pointer;
  font-family:monospace; font-size:12px;
  border-bottom:1px solid #f0f0f0; white-space:pre;
  overflow:hidden; text-overflow:ellipsis;
}
.qe-history-menu li:hover  { background:#e8f0fe; }
.qe-history-menu .qe-hist-clear {
  text-align:center; color:#c0392b; font-family:sans-serif;
  font-size:12px; padding:5px; border-bottom:none;
}
.qe-history-wrap.open .qe-history-menu { display:block; }

/* Context menu */
#qeCtxMenu {
  display:none; position:fixed; z-index:99999;
  background:#fff; border:1px solid #bbb;
  border-radius:4px; box-shadow:0 4px 14px rgba(0,0,0,.2);
  min-width:200px; padding:4px 0;
}
#qeCtxMenu li {
  list-style:none; padding:7px 16px; cursor:pointer;
  font-size:13px; white-space:nowrap;
}
#qeCtxMenu li:hover { background:#e8f0fe; }
#qeCtxMenu .ctx-sep { height:1px; background:#eee; margin:3px 0; padding:0; cursor:default; }
#qeCtxMenu li i   { width:18px; margin-right:6px; color:#555; }

/* Copy flash */
.qe-copied-badge {
  display:none; background:#27ae60; color:#fff;
  font-size:11px; padding:2px 8px; border-radius:10px;
}

/* ── Schema browser ─────────────────────────────────── */
.qe-browser {
  display:flex; flex-wrap:wrap; gap:6px; align-items:center;
  padding:6px 10px; background:#eef4ea;
  border:1px solid #d4e2cb; border-radius:4px;
}
.qe-browser label { font-size:12px; margin:0 2px 0 0; font-weight:600; color:#456; }
.qe-browser select, .qe-browser input[type=text] {
  font-size:12px; height:28px; padding:2px 6px;
  border:1px solid #bbb; border-radius:3px; background:#fff;
}
.qe-browser .btn { font-size:12px; padding:3px 10px; }

/* Searchable object picker (ui-select) sized to sit in the toolbar row */
.qe-browser .qe-obj { width:300px; flex:0 0 auto; }
.qe-browser .qe-obj .ui-select-toggle {
  height:28px; padding:3px 22px 3px 8px; font-size:12px;
  line-height:20px; text-align:left; border-radius:3px;
}
.qe-browser .qe-obj .ui-select-match-text {
  overflow:hidden; text-overflow:ellipsis; white-space:nowrap;
}
.qe-browser .qe-obj input.ui-select-search { height:28px; font-size:12px; }
.qe-browser .qe-obj .ui-select-placeholder { color:#999; }
/* The list is appended to <body>, so it needs its own stacking and sizing */
.ui-select-bootstrap .ui-select-choices { max-height:320px; font-size:12px; }
.ui-select-container.open > .ui-select-dropdown { z-index:9500; }

.qe-search-wrap { position:relative; display:inline-block; }
.qe-search-menu {
  position:absolute; top:100%; left:0; z-index:9000;
  background:#fff; border:1px solid #ccc; border-radius:4px;
  min-width:360px; max-height:280px; overflow-y:auto;
  box-shadow:0 4px 12px rgba(0,0,0,.15);
}
.qe-search-menu li {
  list-style:none; padding:6px 12px; cursor:pointer;
  font-size:12px; border-bottom:1px solid #f0f0f0;
}
.qe-search-menu li:hover { background:#e8f0fe; }
.qe-search-menu .qe-hit-type {
  float:right; font-size:10px; color:#fff; background:#7f8c8d;
  border-radius:8px; padding:0 7px; margin-left:8px;
}

/* ── Generated script panel ─────────────────────────── */
.qe-script-panel {
  border:1px solid #ccc; border-radius:4px; overflow:hidden;
}
.qe-script-head {
  display:flex; flex-wrap:wrap; gap:6px; align-items:center;
  padding:5px 8px; background:#eceff1; border-bottom:1px solid #ddd;
}
.qe-script-head .qe-script-title {
  font-weight:600; font-size:12px; color:#37474f;
}
.qe-script-head .btn { font-size:12px; padding:2px 9px; }
#qeScriptText {
  width:100%; box-sizing:border-box; border:none; margin:0;
  font-family:"Consolas","Courier New",monospace; font-size:12px;
  background:#1e1e1e; color:#9cdcfe; padding:10px;
  min-height:180px; resize:vertical;
}

/* ── Statement results ──────────────────────────────── */
.qe-stmt-table { width:100%; font-size:12px; border-collapse:collapse; }
.qe-stmt-table th, .qe-stmt-table td {
  border:1px solid #e4e4e4; padding:3px 8px; text-align:left;
}
.qe-stmt-table th { background:#f5f5f5; font-weight:600; }
.qe-stmt-table td.qe-num { text-align:right; }
.qe-stmt-sql { font-family:monospace; color:#666; }
.qe-stmt-ok   { color:#27ae60; }
.qe-stmt-bad  { color:#c0392b; font-weight:600; }

/* ── Column picker ──────────────────────────────────── */
.qe-colpick {
  border:1px solid #ddd; border-radius:4px; background:#fcfcfc;
  padding:8px 10px; max-height:170px; overflow-y:auto;
}
.qe-colpick .qe-col-item {
  display:inline-block; width:210px; font-size:12px;
  padding:2px 0; vertical-align:top;
}
.qe-colpick .qe-col-item label { font-weight:normal; cursor:pointer; margin:0; }
</style>

<div class="wrapper-md">
  <div class="panel panel-default panel-default-form">
    <%@include file="/views/layout/panel-header-form.jsp"%>
    <div class="panel-body">

      <div class="qe-wrap" ng-controller="queryMasterListCtrl">

        <!-- ── Schema Browser ─────────────────────────────── -->
        <div class="qe-browser">

          <label>Schema</label>
          <select ng-model="browser.schema" ng-change="loadObjects()"
                  ng-options="s.id as s.text for s in schemaList"></select>

          <label>Type</label>
          <select ng-model="browser.type" ng-change="loadObjects()"
                  ng-options="t.id as t.text for t in typeList"></select>

          <label>Object</label>
          <!-- Type-ahead over the objects in the chosen schema -->
          <ui-select class="qe-obj" ng-model="browser.object" appendToBody="true"
                     title="Type to search the objects in this schema">
            <ui-select-match placeholder="Search or select an object…">
              {{$select.selected.text}}
            </ui-select-match>
            <ui-select-choices repeat="o.id as o in objectList | filter: $select.search">
              <div ng-bind-html="o.text | highlight: $select.search"></div>
            </ui-select-choices>
          </ui-select>

          <button type="button" class="btn btn-success" ng-click="getScript()"
                  title="Show the CREATE script for the selected object">
            <i class="fa fa-file-code-o"></i> Get Script
          </button>

          <button type="button" class="btn btn-default" ng-click="templateFor('select')"
                  title="Put a SELECT template in the editor">SELECT</button>
          <button type="button" class="btn btn-default" ng-click="templateFor('insert')"
                  title="Put an INSERT template in the editor">INSERT</button>
          <button type="button" class="btn btn-default" ng-click="templateFor('update')"
                  title="Put an UPDATE template in the editor">UPDATE</button>
          <button type="button" class="btn btn-default" ng-click="templateFor('delete')"
                  title="Put a DELETE template in the editor">DELETE</button>

          <span style="flex:1"></span>

          <!-- Cross-schema object search -->
          <div class="qe-search-wrap">
            <input type="text" ng-model="browser.search" style="width:180px"
                   placeholder="find table / view / function"
                   ng-keypress="$event.which === 13 && searchObjects()" />
            <ul class="qe-search-menu" ng-if="searchHits.length">
              <li ng-repeat="hit in searchHits" ng-click="pickSearchHit(hit)"
                  title="{{hit.schema_name}}.{{hit.object_name}}">
                <span class="qe-hit-type">{{hit.object_type}}</span>
                {{hit.schema_name}}.{{hit.object_name}}
              </li>
            </ul>
          </div>
          <button type="button" class="btn btn-default" ng-click="searchObjects()"
                  title="Search objects by name">
            <i class="fa fa-search"></i>
          </button>

        </div>

        <!-- ── Editor Toolbar ──────────────────────────────── -->
        <div class="qe-toolbar">

          <button type="button" class="btn btn-success" ng-click="save()"
                  ng-disabled="running" title="Run the whole script (Ctrl+Enter)">
            <i class="fa fa-play"></i> Run
          </button>

          <button type="button" class="btn btn-primary" ng-click="runSelection()"
                  ng-disabled="running"
                  title="Run only the highlighted SQL (Ctrl+Shift+Enter)">
            <i class="fa fa-i-cursor"></i> Run Selection
          </button>

          <button type="button" class="btn btn-default" ng-click="explain(false)"
                  title="Show the query plan without running it">
            <i class="fa fa-sitemap"></i> Explain
          </button>

          <button type="button" class="btn btn-default" ng-click="explain(true)"
                  title="Run a SELECT and show the plan with real timings">
            <i class="fa fa-tachometer"></i> Explain Analyze
          </button>

          <button type="button" class="btn btn-default" ng-click="formatSQL()"
                  title="Beautify / format SQL">
            <i class="fa fa-align-left"></i> Format SQL
          </button>

          <button type="button" class="btn btn-default" ng-click="clearQuery()"
                  title="Clear editor">
            <i class="fa fa-times"></i> Clear
          </button>

          <!-- History -->
          <div class="qe-history-wrap" id="qeHistoryWrap">
            <button type="button" class="btn btn-default" ng-click="toggleHistory()"
                    title="Query history (last 20)">
              <i class="fa fa-history"></i> History
              <i class="fa fa-caret-down"></i>
            </button>
            <ul class="qe-history-menu" id="qeHistoryMenu">
              <li ng-if="queryHistory.length == 0" style="color:#888; font-family:sans-serif;">
                No history yet
              </li>
              <li ng-repeat="h in queryHistory track by $index"
                  ng-click="loadHistory(h)" title="{{h}}">{{h}}</li>
              <li class="qe-hist-clear" ng-if="queryHistory.length > 0"
                  ng-click="clearHistory()">
                <i class="fa fa-trash"></i> Clear History
              </li>
            </ul>
          </div>

          <label style="font-size:12px; font-weight:normal; margin:0 0 0 8px;"
                 title="Run every statement in one transaction — if any fails, all are rolled back">
            <input type="checkbox" ng-model="queryEditor.runInTransaction" />
            Run in transaction
          </label>

          <span style="flex:1"></span>

          <button type="button" class="btn btn-primary" ng-click="exportExcel()"
                  title="Export to Excel">
            <i class="fa fa-file-excel-o"></i> Export Excel
            <a id="queryExport" style="display:none" href="filePath/Query.xls" download="Query.xls"></a>
          </button>

          <button type="button" class="btn btn-info" ng-click="exportCSV()"
                  title="Export results as CSV">
            <i class="fa fa-file-text-o"></i> Export CSV
          </button>

        </div>

        <!-- ── SQL Textarea ───────────────────────────────── -->
        <div class="qe-editor-block">
          <textarea id="qeSqlTextarea"
                    rows="7"
                    placeholder="Type your SQL here… SELECT, INSERT, UPDATE, DELETE, ALTER, CREATE — separate several statements with ';'  (Ctrl+Enter to run, Ctrl+Shift+Enter to run the selection)"
                    ng-model="queryEditor.querycheck"></textarea>
        </div>

        <!-- ── Status Bar ─────────────────────────────────── -->
        <div class="qe-status" ng-show="statusVisible">
          <span>
            <b>Rows:</b>
            <span class="qe-badge">{{rowCount}}</span>
          </span>
          <span ng-show="rowsAffected > 0">
            <b>Affected:</b>
            <span class="qe-badge qe-badge-affected">{{rowsAffected}}</span>
          </span>
          <span class="qe-time" ng-show="execTime > 0">
            <i class="fa fa-clock-o"></i> {{execTime}} ms
          </span>
          <span ng-show="statusMessage"
                ng-class="statusIsError ? 'qe-msg-error' : 'qe-msg'">
            <i class="fa" ng-class="statusIsError ? 'fa-exclamation-triangle' : 'fa-check-circle'"></i>
            {{statusMessage}}
          </span>
          <span ng-show="lastQuery" style="color:#888; font-style:italic; overflow:hidden; text-overflow:ellipsis; white-space:nowrap; max-width:420px;">
            {{lastQueryShort}}
          </span>
          <span class="qe-copied-badge" id="qeCopiedBadge">
            <i class="fa fa-check"></i> Copied!
          </span>
        </div>

        <!-- ── Per-statement report (multi-statement scripts) ── -->
        <div ng-show="statementResults.length > 1">
          <table class="qe-stmt-table">
            <thead>
              <tr>
                <th style="width:40px">#</th>
                <th style="width:110px">Statement</th>
                <th style="width:80px">Rows</th>
                <th style="width:80px">Time</th>
                <th>SQL</th>
              </tr>
            </thead>
            <tbody>
              <tr ng-repeat="st in statementResults">
                <td class="qe-num">{{st.sequence}}</td>
                <td>
                  <i class="fa" ng-class="st.success ? 'fa-check qe-stmt-ok' : 'fa-times qe-stmt-bad'"></i>
                  {{st.statementType}}
                </td>
                <td class="qe-num">
                  {{ st.rowsAffected >= 0 ? st.rowsAffected : st.rowCount }}
                </td>
                <td class="qe-num">{{st.elapsedMs}} ms</td>
                <td class="qe-stmt-sql">
                  {{st.sql}}
                  <div class="qe-stmt-bad" ng-if="!st.success">{{st.message}}</div>
                </td>
              </tr>
            </tbody>
          </table>
        </div>

        <!-- ── Generated Script Panel ─────────────────────── -->
        <div class="qe-script-panel" ng-show="script.visible">
          <div class="qe-script-head">
            <span class="qe-script-title">
              <i class="fa fa-file-code-o"></i> {{script.title}}
            </span>
            <span style="flex:1"></span>
            <button type="button" class="btn btn-default" ng-click="copyScript()">
              <i class="fa fa-clipboard"></i> Copy
            </button>
            <button type="button" class="btn btn-default" ng-click="scriptToEditor()">
              <i class="fa fa-level-up"></i> Send to Editor
            </button>
            <button type="button" class="btn btn-default" ng-click="downloadScript()">
              <i class="fa fa-download"></i> Download .sql
            </button>
            <button type="button" class="btn btn-default" ng-click="closeScript()">
              <i class="fa fa-times"></i>
            </button>
          </div>
          <textarea id="qeScriptText" rows="14" ng-model="script.text"></textarea>
        </div>

        <!-- ── Results Section ────────────────────────────── -->
        <div id="qeResultsSection" ng-show="rowCount > 0">

          <!-- Results toolbar -->
          <div class="qe-results-toolbar">
            <button type="button" class="btn btn-default btn-xs" ng-click="copyAllTSV()"
                    title="Copy all results as tab-separated (paste into Excel/Sheets)">
              <i class="fa fa-clipboard"></i> Copy All (TSV)
            </button>
            <button type="button" class="btn btn-default btn-xs" ng-click="copySelectedTSV()"
                    title="Copy selected rows">
              <i class="fa fa-check-square-o"></i> Copy Selected
            </button>
            <button type="button" class="btn btn-default btn-xs" ng-click="copyAllCSV()"
                    title="Copy as CSV">
              <i class="fa fa-file-text-o"></i> Copy as CSV
            </button>

            <span style="width:1px; height:20px; background:#ccc;"></span>

            <button type="button" class="btn btn-warning btn-xs" ng-click="generateInserts()"
                    title="Turn every returned row into an INSERT statement">
              <i class="fa fa-code"></i> Generate INSERT Script
            </button>
            <input type="text" ng-model="insertGen.table" style="width:170px; height:24px; font-size:12px;"
                   placeholder="target table (optional)"
                   title="Leave blank to use the table from the query's FROM clause" />
            <button type="button" class="btn btn-default btn-xs" ng-click="toggleColumnPicker()"
                    title="Choose which columns go into the INSERT statements">
              <i class="fa" ng-class="insertGen.showColumns ? 'fa-caret-down' : 'fa-caret-right'"></i>
              Columns ({{resultColumns.length}})
            </button>

            <span style="flex:1"></span>
            <button type="button" class="btn btn-default btn-xs" ng-click="toggleFullscreen()"
                    title="Toggle fullscreen results">
              <i class="fa" ng-class="isFullscreen ? 'fa-compress' : 'fa-expand'"></i>
              {{isFullscreen ? 'Exit Fullscreen' : 'Fullscreen'}}
            </button>
          </div>

          <!-- Column picker for INSERT generation -->
          <div class="qe-colpick" ng-show="insertGen.showColumns">
            <div style="margin-bottom:6px;">
              <button type="button" class="btn btn-default btn-xs" ng-click="allColumns(true)">
                Select all
              </button>
              <button type="button" class="btn btn-default btn-xs" ng-click="allColumns(false)">
                Clear all
              </button>
              <span style="font-size:11px; color:#888; margin-left:8px;">
                Only the ticked columns appear in the generated INSERT statements.
              </span>
            </div>
            <div class="qe-col-item" ng-repeat="c in resultColumns">
              <label>
                <input type="checkbox" ng-model="columnPicks[c]" /> {{c}}
              </label>
            </div>
          </div>

          <div id="jqgrid">
            <table id="queryEditorGrid"></table>
            <div id="queryEditorPage"></div>
          </div>

        </div>

      </div><!-- /qe-wrap -->
    </div><!-- /panel-body -->
  </div><!-- /panel -->
</div><!-- /wrapper-md -->

<!-- ── Right-click Context Menu ──────────────────────── -->
<ul id="qeCtxMenu">
  <li id="ctxCopyCell">
    <i class="fa fa-i-cursor"></i> Copy Cell Value
  </li>
  <li id="ctxCopyRow">
    <i class="fa fa-list-ul"></i> Copy Row (TSV)
  </li>
  <li id="ctxCopyRowCSV">
    <i class="fa fa-file-text-o"></i> Copy Row (CSV)
  </li>
  <li class="ctx-sep"></li>
  <li id="ctxCopyAll">
    <i class="fa fa-clipboard"></i> Copy All Rows (TSV)
  </li>
  <li id="ctxCopyAllCSV">
    <i class="fa fa-file-text-o"></i> Copy All Rows (CSV)
  </li>
  <li class="ctx-sep"></li>
  <li id="ctxInsertRow">
    <i class="fa fa-code"></i> Generate INSERT Script
  </li>
  <li id="ctxExportCSV">
    <i class="fa fa-download"></i> Export as CSV
  </li>
</ul>

<script>
/* Attach keyboard shortcuts — runs after AngularJS bootstraps */
$(document).off('keydown.qerun').on('keydown.qerun', '#qeSqlTextarea', function(e) {
  if ((e.ctrlKey || e.metaKey) && e.key === 'Enter') {
    e.preventDefault();
    var scope = angular.element($('#qeSqlTextarea')).scope();
    if (!scope) { return; }
    // Ctrl+Shift+Enter runs only the highlighted SQL.
    scope.$apply(function(s){ e.shiftKey ? s.runSelection() : s.save(); });
  }
});

/* Close history, search results and context menu on outside click */
$(document).off('click.qeclose').on('click.qeclose', function(e) {
  if (!$(e.target).closest('#qeHistoryWrap').length) {
    $('#qeHistoryWrap').removeClass('open');
  }
  if (!$(e.target).closest('#qeCtxMenu').length) {
    $('#qeCtxMenu').hide();
  }
});
</script>
