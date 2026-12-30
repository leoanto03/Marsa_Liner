<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<style>
/* ── Toolbars ───────────────────────────────────────── */
.lv-toolbar {
  display:flex; flex-wrap:wrap; align-items:center; gap:6px;
  background:#f5f5f5; border:1px solid #ddd; border-radius:4px;
  padding:6px 10px; margin-bottom:6px;
}
.lv-toolbar .btn { font-size:12px; padding:3px 10px; }
.lv-toolbar label { font-size:12px; font-weight:600; color:#456; margin:0 2px 0 0; }
.lv-toolbar input[type=text], .lv-toolbar input[type=number],
.lv-toolbar input[type=date], .lv-toolbar select {
  font-size:12px; height:28px; padding:2px 6px;
  border:1px solid #bbb; border-radius:3px; background:#fff;
}
.lv-toolbar .lv-check { font-weight:normal; font-size:12px; margin:0 0 0 6px; }
.lv-sep { width:1px; height:22px; background:#ccc; }

/* Level chips */
.lv-chip {
  font-size:11px; padding:3px 10px; border-radius:11px; cursor:pointer;
  border:1px solid transparent; user-select:none; white-space:nowrap;
}
.lv-chip.off { background:#e9e9e9 !important; color:#999 !important; border-color:#ddd; }
.lv-chip-error { background:#e74c3c; color:#fff; }
.lv-chip-warn  { background:#e67e22; color:#fff; }
.lv-chip-info  { background:#3498db; color:#fff; }
.lv-chip-debug { background:#7f8c8d; color:#fff; }
.lv-chip-other { background:#bdc3c7; color:#333; }

/* ── Status bar ─────────────────────────────────────── */
.lv-status {
  display:flex; flex-wrap:wrap; gap:14px; align-items:center;
  font-size:12px; color:#555; padding:4px 10px;
  background:#fafafa; border:1px solid #e8e8e8;
  border-radius:4px 4px 0 0; border-bottom:none;
}
.lv-status .lv-badge {
  background:#337ab7; color:#fff; border-radius:10px;
  padding:1px 8px; font-size:11px;
}
.lv-status .lv-badge-err  { background:#e74c3c; }
.lv-status .lv-badge-warn { background:#e67e22; }
.lv-status .lv-muted { color:#999; }
.lv-status .lv-note  { color:#8a6d3b; }

/* ── Console body ───────────────────────────────────── */
#lvBody {
  background:#1e1e1e; color:#d4d4d4;
  font-family:"Consolas","Courier New",monospace; font-size:12px;
  line-height:1.45;
  height:540px; overflow:auto;
  border:1px solid #333; border-radius:0 0 4px 4px;
  padding:6px 0;
}
.lv-row { display:flex; padding:0 8px; white-space:pre; }
.lv-row:hover { background:#2a2d2e; }
#lvBody.lv-wrap .lv-row { white-space:pre-wrap; word-break:break-word; }

.lv-no {
  flex:0 0 62px; text-align:right; padding-right:10px;
  color:#5a5a5a; user-select:none;
}
.lv-ts {
  flex:0 0 152px; padding-right:10px; color:#569cd6; user-select:none;
}
.lv-ts-derived { color:#4a7ba7; font-style:italic; }
.lv-ts-none    { color:#444; }
.lv-txt { flex:1 1 auto; }

/* Severity colouring */
.lv-error .lv-txt { color:#ff6b6b; }
.lv-warn  .lv-txt { color:#ffc46b; }
.lv-info  .lv-txt { color:#9cdcfe; }
.lv-debug .lv-txt { color:#8f8f8f; }
.lv-other .lv-txt { color:#d4d4d4; }
.lv-trace .lv-txt { color:#7a7a7a; font-style:italic; }

.lv-error { background:rgba(231,76,60,.10); }
.lv-warn  { background:rgba(230,126,34,.08); }

.lv-hit { background:#f1c40f; color:#000; border-radius:2px; }

.lv-empty {
  color:#888; font-style:italic; padding:24px; text-align:center;
  font-family:sans-serif;
}
.lv-errorbox {
  color:#a94442; background:#f2dede; border:1px solid #ebccd1;
  border-radius:4px; padding:8px 12px; font-size:12px; margin-bottom:6px;
}
.lv-notebox {
  color:#8a6d3b; background:#fcf8e3; border:1px solid #faebcc;
  border-radius:4px; padding:8px 12px; font-size:12px; margin-bottom:6px;
}

/* Fullscreen */
.lv-fullscreen {
  position:fixed !important; top:0; left:0; right:0; bottom:0;
  z-index:9990; background:#fff; padding:10px;
  box-sizing:border-box; overflow:auto; margin:0;
}
.lv-fullscreen #lvBody { height:calc(100vh - 250px); }
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" id="lvPanel">
		<%@include file="/views/layout/panel-header-no-inputs.jsp"%>
		<div class="panel-body float-left padding-0">

			<!-- ── Log file + history ────────────────────────── -->
			<div class="lv-toolbar">

				<label>Log file</label>
				<select ng-model="view.path" ng-change="onLogFileChange()" style="min-width:250px"
						title="Every log file in the Tomcat logs directory">
					<option value="">(server default - catalina.out)</option>
					<option ng-repeat="f in logFiles" value="{{f.fullPath}}">
						{{f.name}} &mdash; {{f.sizeText}} &mdash; {{f.modified}}
					</option>
				</select>

				<button type="button" class="btn btn-default" ng-click="loadLogFiles()"
						title="Re-scan the logs directory">
					<i class="fa fa-folder-open-o"></i>
				</button>

				<span class="lv-sep"></span>

				<label>From</label>
				<input type="text" ng-model="view.fromDate" style="width:150px"
					   placeholder="YYYY-MM-DD HH:mm" />
				<label>To</label>
				<input type="text" ng-model="view.toDate" style="width:150px"
					   placeholder="YYYY-MM-DD HH:mm" />

				<button type="button" class="btn btn-primary" ng-click="applyRange()"
						title="Show only lines within this window">
					<i class="fa fa-calendar"></i> Go
				</button>

				<button type="button" class="btn btn-default" ng-click="showDay(0)">Today</button>
				<button type="button" class="btn btn-default" ng-click="showDay(-1)">Yesterday</button>
				<button type="button" class="btn btn-default" ng-click="backToTail()"
						title="Back to the newest lines">
					<i class="fa fa-fast-forward"></i> Latest
				</button>

				<span style="flex:1"></span>

				<button type="button" class="btn btn-success" ng-click="downloadFile()"
						title="Download the whole log file from the server">
					<i class="fa fa-download"></i> Download Log
				</button>

				<button type="button" class="btn btn-warning" ng-click="openFileOverride()"
						title="Push a replacement .js/.jsp file onto this server">
					<i class="fa fa-exchange"></i> JS/JSP Override
				</button>
			</div>

			<!-- ── Controls ──────────────────────────────────── -->
			<div class="lv-toolbar">

				<button type="button" class="btn btn-success" ng-click="refresh()"
						ng-disabled="loading" title="Re-read the log now">
					<i class="fa" ng-class="loading ? 'fa-spinner fa-spin' : 'fa-refresh'"></i>
					Refresh
				</button>

				<label class="lv-check">
					<input type="checkbox" ng-model="view.autoRefresh"
						   ng-change="toggleAutoRefresh()" />
					Auto
				</label>
				<select ng-model="view.intervalSec" ng-disabled="!view.autoRefresh">
					<option value="5">5s</option>
					<option value="10">10s</option>
					<option value="30">30s</option>
					<option value="60">60s</option>
				</select>

				<span class="lv-sep"></span>

				<label>Lines</label>
				<input type="number" min="1" step="100" ng-model="view.lines"
					   ng-change="refresh()" style="width:90px"
					   title="How many lines to read" />

				<span class="lv-sep"></span>

				<input type="text" ng-model="view.search" style="width:230px"
					   placeholder="find in the whole file…"
					   title="Searched on the server, across the entire file" />
				<button type="button" class="btn btn-default" ng-click="clearSearch()"
						ng-show="view.search" title="Clear search">
					<i class="fa fa-times"></i>
				</button>

				<span style="flex:1"></span>

				<button type="button" class="btn btn-default" ng-click="copyLog()"
						title="Copy the lines currently shown">
					<i class="fa fa-clipboard"></i> Copy
				</button>
				<button type="button" class="btn btn-default" ng-click="downloadView()"
						title="Download just what is on screen">
					<i class="fa fa-file-text-o"></i> Save View
				</button>
				<button type="button" class="btn btn-default" ng-click="toggleFullscreen()"
						title="Toggle fullscreen">
					<i class="fa" ng-class="isFullscreen ? 'fa-compress' : 'fa-expand'"></i>
				</button>
			</div>

			<!-- ── Filters ───────────────────────────────────── -->
			<div class="lv-toolbar">

				<label>Show</label>
				<span class="lv-chip lv-chip-error" ng-class="{off: !levels.error}"
					  ng-click="toggleLevel('error')">ERROR</span>
				<span class="lv-chip lv-chip-warn" ng-class="{off: !levels.warn}"
					  ng-click="toggleLevel('warn')">WARN</span>
				<span class="lv-chip lv-chip-info" ng-class="{off: !levels.info}"
					  ng-click="toggleLevel('info')">INFO</span>
				<span class="lv-chip lv-chip-debug" ng-class="{off: !levels.debug}"
					  ng-click="toggleLevel('debug')">DEBUG</span>
				<span class="lv-chip lv-chip-other" ng-class="{off: !levels.other}"
					  ng-click="toggleLevel('other')">OTHER</span>

				<button type="button" class="btn btn-default" ng-click="errorsOnly()"
						title="Show only ERROR and WARN lines">
					<i class="fa fa-exclamation-triangle"></i> Problems only
				</button>
				<button type="button" class="btn btn-default" ng-click="showAllLevels()">All</button>

				<span class="lv-sep"></span>

				<label class="lv-check">
					<input type="checkbox" ng-model="view.showTime" /> Timestamps
				</label>
				<label class="lv-check">
					<input type="checkbox" ng-model="view.hideTrace" /> Hide stack traces
				</label>
				<label class="lv-check">
					<input type="checkbox" ng-model="view.newestFirst" /> Newest first
				</label>
				<label class="lv-check">
					<input type="checkbox" ng-model="view.wrap" /> Wrap
				</label>
				<label class="lv-check" title="Jump to the newest line after each refresh">
					<input type="checkbox" ng-model="view.follow" /> Follow
				</label>

				<span style="flex:1"></span>

				<button type="button" class="btn btn-default" ng-click="scrollTop()" title="Top">
					<i class="fa fa-angle-double-up"></i>
				</button>
				<button type="button" class="btn btn-default" ng-click="scrollBottom()" title="Bottom">
					<i class="fa fa-angle-double-down"></i>
				</button>
			</div>

			<div class="lv-errorbox" ng-show="loadError">
				<i class="fa fa-exclamation-triangle"></i> {{loadError}}
			</div>

			<div class="lv-notebox" ng-show="legacyMode">
				<i class="fa fa-info-circle"></i>
				Reading through the older endpoint, which returns a fixed block of lines with no
				timestamps. Deploy the serverLog endpoint to enable log history, date filtering
				and download.
			</div>

			<div class="lv-notebox" ng-show="meta.scanTruncated">
				<i class="fa fa-info-circle"></i>
				This file is large - the scan stopped at its budget before reaching the end.
				Narrow the date range to look further back.
			</div>

			<!-- ── Status ────────────────────────────────────── -->
			<div class="lv-status">
				<span>
					<b>Showing</b>
					<span class="lv-badge">{{matchCount}}</span>
					of {{fetchedCount}} read
				</span>
				<span ng-show="counts.error > 0">
					<b>Errors</b> <span class="lv-badge lv-badge-err">{{counts.error}}</span>
				</span>
				<span ng-show="counts.warn > 0">
					<b>Warnings</b> <span class="lv-badge lv-badge-warn">{{counts.warn}}</span>
				</span>
				<span class="lv-muted" ng-show="meta.firstTimestamp">
					<i class="fa fa-calendar-o"></i>
					{{meta.firstTimestamp}} &rarr; {{meta.lastTimestamp}}
				</span>
				<span class="lv-muted" ng-show="meta.linesScanned">
					scanned {{meta.linesScanned}} line(s) of {{meta.fileSizeText}}
				</span>
				<span class="lv-muted" ng-show="lastRefresh">
					<i class="fa fa-clock-o"></i> refreshed {{lastRefresh | date:'HH:mm:ss'}}
				</span>
				<span style="flex:1"></span>
				<span class="lv-muted" ng-show="meta.serverStarted">
					server up since {{meta.serverStarted}}
				</span>
			</div>

			<!-- ── Console ───────────────────────────────────── -->
			<div id="lvBody" ng-class="{'lv-wrap': view.wrap}">

				<div class="lv-empty" ng-show="!visibleLines.length && !loading">
					<span ng-if="fetchedCount === 0">No log lines were returned for this selection.</span>
					<span ng-if="fetchedCount > 0">No line matches the current filters.</span>
				</div>

				<div class="lv-row" ng-repeat="ln in visibleLines track by $index"
					 ng-class="'lv-' + ln.cls">
					<span class="lv-no">{{ln.n}}</span>
					<span class="lv-ts" ng-if="view.showTime"
						  ng-class="{'lv-ts-derived': ln.origin === 'DERIVED' || ln.origin === 'INHERITED',
									 'lv-ts-none': !ln.ts}"
						  title="{{ln.origin === 'EXACT' ? 'Printed on the line' :
								   ln.origin === 'DERIVED' ? 'Derived from %relative and the JVM start' :
								   ln.origin === 'INHERITED' ? 'Inherited from the line above' :
								   'No timestamp could be established'}}">{{ln.ts || '—'}}</span>
					<span class="lv-txt" ng-if="!searchActive">{{ln.text}}</span>
					<span class="lv-txt" ng-if="searchActive" ng-bind-html="ln.html"></span>
				</div>

			</div>

			<div style="padding:6px 10px; font-size:11px; color:#888;" ng-show="meta">
				Timestamps: <b>{{meta.exactCount}}</b> read from the line,
				<b>{{meta.derivedCount}}</b> derived from %relative
				<span ng-show="meta.undatedCount > 0">, <b>{{meta.undatedCount}}</b> could not be dated</span>.
				Derived times are shown in a dimmer italic.
			</div>

		</div>
	</div>
</div>
