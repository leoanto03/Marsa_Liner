<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%-- 2-Nov-2026: Error Log console (errorLogCtrl.js, css/audit-console.css, kit: auditConsoleKit.js). KPI cards across the top (a click sets the status filter), a filter bar, and a master / detail
     split: the error list on the left and the inspector on the right (docked from 1200px, a sliding drawer below; opened by a row click / Enter, closed by Esc). Inspector tabs: Overview,
     Request (the payload as an interactive JSON tree) and Stack trace (highlighted, application frames marked). Log data is hostile text: bound with {{ }} / ng-bind only. --%>
<div class="breadcrumb-wrapper ac-page">
 <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
  <div class="row m-n">
   <div class="col-md-12 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
    <state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs>
   </div>
  </div>
 </div>
 <input type="hidden" value="${form_code}" id="form_code_id">

 <div class="ac-root no-audit" ac-root data-theme="{{theme}}" data-screen="errors">
  <div class="ac-live ac-sr" role="status" aria-live="polite"></div>

  <header class="ac-head">
   <div class="ac-head-main">
    <span class="ac-head-ico ac-head-ico--bad" aria-hidden="true"><i class="fa fa-bug"></i></span>
    <div class="ac-head-txt">
     <h1 class="ac-title">Error Log</h1>
     <p class="ac-sub">Server exceptions and failed requests &ndash; grouped, searchable and traceable to the screen and user.</p>
    </div>
   </div>
   <div class="ac-head-tools">
    <button type="button" class="ac-btn ac-btn--icon" ng-click="toggleTheme()" ng-attr-aria-label="{{theme === 'dark' ? 'Switch to the light theme' : 'Switch to the dark theme'}}"
     ng-attr-title="{{theme === 'dark' ? 'Light theme' : 'Dark theme'}}"><i class="fa" ng-class="theme === 'dark' ? 'fa-sun-o' : 'fa-moon-o'" aria-hidden="true"></i></button>
   </div>
  </header>

  <%-- ------------------------------------------------------------------ KPI cards (computed over the filter without the status: a click on a card sets the status) --%>
  <section class="ac-kpirow ac-kpirow--err" aria-label="Error summary">
   <button type="button" class="ac-kpi ac-tone-accent" ng-class="{'is-on': !f.status}" aria-pressed="{{!f.status}}" ng-click="cardStatus('')" title="Show every error">
    <span class="ac-kpi-ico" aria-hidden="true"><i class="fa fa-bug"></i></span>
    <span class="ac-kpi-body">
     <span class="ac-kpi-num" ng-if="kpi" ng-bind="num(kpi.total)"></span><span class="ac-skel ac-skel--num" ng-if="!kpi" aria-hidden="true"></span>
     <span class="ac-kpi-lbl">Total errors</span>
    </span>
   </button>
   <button type="button" class="ac-kpi ac-tone-bad" ng-class="{'is-on': f.status === '5xx'}" aria-pressed="{{f.status === '5xx'}}" ng-click="cardStatus('5xx')" title="Show only server errors (HTTP 5xx)">
    <span class="ac-kpi-ico" aria-hidden="true"><i class="fa fa-exclamation-triangle"></i></span>
    <span class="ac-kpi-body">
     <span class="ac-kpi-num" ng-if="kpi" ng-bind="num(kpi.serverErrors)"></span><span class="ac-skel ac-skel--num" ng-if="!kpi" aria-hidden="true"></span>
     <span class="ac-kpi-lbl">Server exceptions</span><span class="ac-kpi-sub">5xx</span>
    </span>
   </button>
   <button type="button" class="ac-kpi ac-tone-warn" ng-class="{'is-on': f.status === '4xx'}" aria-pressed="{{f.status === '4xx'}}" ng-click="cardStatus('4xx')" title="Show only client failures (HTTP 4xx)">
    <span class="ac-kpi-ico" aria-hidden="true"><i class="fa fa-ban"></i></span>
    <span class="ac-kpi-body">
     <span class="ac-kpi-num" ng-if="kpi" ng-bind="num(kpi.clientErrors)"></span><span class="ac-skel ac-skel--num" ng-if="!kpi" aria-hidden="true"></span>
     <span class="ac-kpi-lbl">Client failures</span><span class="ac-kpi-sub" ng-if="kpi">4xx &middot; {{num(kpi.affectedUsers)}} user{{kpi.affectedUsers === 1 ? '' : 's'}} affected</span>
    </span>
   </button>
   <div class="ac-kpi ac-kpi--static ac-tone-click">
    <span class="ac-kpi-ico" aria-hidden="true"><i class="fa fa-tags"></i></span>
    <span class="ac-kpi-body">
     <span class="ac-kpi-num" ng-if="kpi" ng-bind="num(kpi.uniqueErrors)"></span><span class="ac-skel ac-skel--num" ng-if="!kpi" aria-hidden="true"></span>
     <span class="ac-kpi-lbl">Unique errors</span><span class="ac-kpi-sub">distinct fingerprints</span>
    </span>
   </div>
   <div class="ac-kpi ac-kpi--spark ac-kpi--static">
    <span class="ac-kpi-lbl">Errors per {{kpi.bucket || 'hour'}}</span>
    <ac-spark series="kpi.series" bucket="kpi.bucket"></ac-spark>
   </div>
  </section>

  <%-- ------------------------------------------------------------------ filters --%>
  <section class="ac-card ac-filters" ng-class="{'is-open': filtersOpen}" aria-label="Filters">
   <button type="button" class="ac-ftoggle" ng-click="filtersOpen = !filtersOpen" aria-expanded="{{!!filtersOpen}}" aria-controls="acFgrid">
    <i class="fa fa-sliders" aria-hidden="true"></i><span>Filters</span><span class="ac-count" ng-if="activeFilters" ng-bind="activeFilters"></span><i class="fa fa-angle-down ac-ftoggle-caret" aria-hidden="true"></i>
   </button>
   <div class="ac-fgrid" id="acFgrid">
    <div class="ac-field ac-s2">
     <label for="acFrom">From</label>
     <ng-bs3-datepicker data-ng-model="f.dateFrom" id="acFrom" name="acFrom" date-format="DD/MM/YYYY" date-picktime="false" friendly-name="From Date"></ng-bs3-datepicker>
    </div>
    <div class="ac-field ac-s2">
     <label for="acTo">To</label>
     <ng-bs3-datepicker data-ng-model="f.dateTo" id="acTo" name="acTo" date-format="DD/MM/YYYY" date-picktime="false" friendly-name="To Date"></ng-bs3-datepicker>
    </div>
    <div class="ac-field ac-s4">
     <span class="ac-label" id="acRangeLbl">Quick range</span>
     <div class="ac-chips" role="group" aria-labelledby="acRangeLbl">
      <button type="button" class="ac-chip" ng-class="{'is-on': range === 'today'}" aria-pressed="{{range === 'today'}}" ng-click="quick('today')">Today</button>
      <button type="button" class="ac-chip" ng-class="{'is-on': range === 'yesterday'}" aria-pressed="{{range === 'yesterday'}}" ng-click="quick('yesterday')">Yesterday</button>
      <button type="button" class="ac-chip" ng-class="{'is-on': range === '7'}" aria-pressed="{{range === '7'}}" ng-click="quick('7')">7 days</button>
      <button type="button" class="ac-chip" ng-class="{'is-on': range === '30'}" aria-pressed="{{range === '30'}}" ng-click="quick('30')">30 days</button>
     </div>
    </div>
    <div class="ac-field ac-s2">
     <label for="acStatus">Status</label>
     <select id="acStatus" class="ac-select" ng-model="f.status" ng-options="s.v as s.l for s in statusList" ng-change="apply()"></select>
    </div>
    <div class="ac-field ac-s2">
     <label for="acTrace">Trace ID</label>
     <input id="acTrace" type="text" class="ac-input ac-mono" placeholder="e.g. 3f2c8d9e" ng-model="f.traceId" ng-model-options="{debounce: 300}" ng-change="apply()" autocomplete="off" spellcheck="false">
    </div>
    <div class="ac-field ac-s3">
     <label for="acExc">Exception</label>
     <input id="acExc" type="text" class="ac-input" placeholder="e.g. NullPointer" ng-model="f.exceptionName" ng-model-options="{debounce: 300}" ng-change="apply()" autocomplete="off">
    </div>
    <div class="ac-field ac-s3">
     <label for="acUserF">User</label>
     <input id="acUserF" type="text" class="ac-input" placeholder="User id or name" ng-model="f.userId" ng-model-options="{debounce: 300}" ng-change="apply()" autocomplete="off">
    </div>
    <div class="ac-field ac-s3">
     <label for="acEndpoint">Endpoint</label>
     <input id="acEndpoint" type="text" class="ac-input ac-mono" placeholder="e.g. /app/dainvoice" ng-model="f.endpoint" ng-model-options="{debounce: 300}" ng-change="apply()" autocomplete="off" spellcheck="false">
    </div>
    <div class="ac-field ac-s3">
     <label for="acSearch">Search</label>
     <div class="ac-search">
      <i class="fa fa-search" aria-hidden="true"></i>
      <input id="acSearch" type="search" class="ac-input" placeholder="Message, endpoint, exception, user" ng-model="f.q" ng-model-options="{debounce: 300}" ng-change="apply()" autocomplete="off">
     </div>
    </div>
   </div>
   <div class="ac-fbar">
    <span class="ac-fnote" ng-if="dateError" role="alert"><i class="fa fa-exclamation-triangle" aria-hidden="true"></i> <span ng-bind="dateError"></span></span>
    <span class="ac-fnote ac-fnote--muted" ng-if="!dateError"><b ng-bind="activeFilters"></b> filter{{activeFilters === 1 ? '' : 's'}} active</span>
    <button type="button" class="ac-link" ng-click="resetFilters()" ng-disabled="!activeFilters && range === '7'"><i class="fa fa-undo" aria-hidden="true"></i> Reset filters</button>
   </div>
  </section>

  <%-- ================================================================== master / detail --%>
  <div class="ac-split" ng-class="{'is-docked': docked}">
   <section class="ac-card ac-master" ac-measure aria-label="Errors">
    <div class="ac-card-head">
     <div class="ac-card-title"><h2>Errors</h2><span class="ac-count" ng-bind="countText"></span></div>
     <div class="ac-card-tools">
      <label class="ac-sortsel">
       <span>Sort</span>
       <select class="ac-select" ng-model="p.sort" ng-options="c.key as c.label for c in columns" ng-change="resort()" aria-label="Sort by"></select>
      </label>
      <button type="button" class="ac-btn" ng-click="refresh()" ng-disabled="busy"><i class="fa fa-refresh" ng-class="{'fa-spin': busy}" aria-hidden="true"></i><span>Refresh</span></button>
      <%-- back to the screen this one is reached from --%>
      <a class="ac-btn" ui-sref="app.master.auditlog.list" title="Back to the Audit Log"><i class="fa fa-list" aria-hidden="true"></i><span>Audit Log</span></a>
      <%-- 3-Nov-2026: the kit wraps Export in <security:authorize access="hasRole('${form_code}_${export}')">.
           Taken off with the server-side screen right (see AuditAccess): this console has no menu row
           of its own, so ${form_code} never resolves and the tag would hide Export permanently. --%>
       <button type="button" class="ac-btn ac-btn--primary" ng-click="exportXlsx()" ng-disabled="exporting || !rows.length"><i class="fa" ng-class="exporting ? 'fa-spinner fa-spin' : 'fa-file-excel-o'" aria-hidden="true"></i><span>Export</span></button>
     </div>
    </div>
    <div class="ac-progress" ng-class="{'is-on': busy && loaded}" aria-hidden="true"></div>

    <div class="ac-gridwrap" id="acGridWrap" ng-if="!error">
     <div class="ac-grid ac-errors" role="grid" aria-label="Errors" aria-busy="{{busy}}">
      <div class="ac-gh" role="row">
       <div class="ac-gc ac-c-time ac-sortable" role="columnheader" tabindex="0" aria-sort="{{ariaSort('occurredAt')}}" ng-click="sortBy('occurredAt')" ng-keydown="sortKey($event, 'occurredAt')">Time<i class="fa" ng-class="sortIcon('occurredAt')" aria-hidden="true"></i></div>
       <div class="ac-gc ac-c-status ac-sortable" role="columnheader" tabindex="0" aria-sort="{{ariaSort('httpStatus')}}" ng-click="sortBy('httpStatus')" ng-keydown="sortKey($event, 'httpStatus')">Status<i class="fa" ng-class="sortIcon('httpStatus')" aria-hidden="true"></i></div>
       <div class="ac-gc ac-c-method" role="columnheader">Method</div>
       <div class="ac-gc ac-c-endpoint ac-sortable" role="columnheader" tabindex="0" aria-sort="{{ariaSort('endpoint')}}" ng-click="sortBy('endpoint')" ng-keydown="sortKey($event, 'endpoint')">Endpoint<i class="fa" ng-class="sortIcon('endpoint')" aria-hidden="true"></i></div>
       <div class="ac-gc ac-c-exc ac-sortable" role="columnheader" tabindex="0" aria-sort="{{ariaSort('exceptionClass')}}" ng-click="sortBy('exceptionClass')" ng-keydown="sortKey($event, 'exceptionClass')">Exception<i class="fa" ng-class="sortIcon('exceptionClass')" aria-hidden="true"></i></div>
       <div class="ac-gc ac-c-msg" role="columnheader">Message</div>
       <div class="ac-gc ac-c-user ac-sortable" role="columnheader" tabindex="0" aria-sort="{{ariaSort('userId')}}" ng-click="sortBy('userId')" ng-keydown="sortKey($event, 'userId')">User<i class="fa" ng-class="sortIcon('userId')" aria-hidden="true"></i></div>
       <div class="ac-gc ac-c-screen" role="columnheader">Screen</div>
       <div class="ac-gc ac-c-rep" role="columnheader"><span class="ac-sr">Repeats</span><i class="fa fa-repeat" aria-hidden="true" title="Repeats"></i></div>
      </div>

      <div class="ac-gbody" role="rowgroup" ng-class="{'is-stale': busy && loaded}">
       <div class="ac-skelrows" ng-if="!loaded && busy" aria-hidden="true">
        <div class="ac-gr ac-gr--skel" ng-repeat="n in skelRows track by $index"><div class="ac-skel"></div><div class="ac-skel"></div><div class="ac-skel"></div><div class="ac-skel"></div></div>
       </div>

       <div class="ac-gr" ng-repeat="e in rows track by e.id" role="row" data-id="{{::e.id}}" tabindex="{{rowTab(e, $first)}}" aria-selected="{{selId === e.id}}"
        ng-class="{'is-selected': selId === e.id}" ng-click="select(e)" ng-keydown="rowKey($event, e)">
        <div class="ac-gc ac-c-time" role="gridcell"><b class="ac-time">{{::e.ui.time}}</b><small>{{::e.ui.date}}</small></div>
        <div class="ac-gc ac-c-status" role="gridcell"><span class="ac-badge ac-http ac-http--{{::e.ui.kind}}"><i class="fa {{::e.ui.icon}}" aria-hidden="true"></i>{{::e.httpStatus}}</span></div>
        <div class="ac-gc ac-c-method" role="gridcell"><span class="ac-method ac-m-{{::e.ui.methodKey}}" ng-if="::e.ui.method">{{::e.ui.method}}</span></div>
        <div class="ac-gc ac-c-endpoint" role="gridcell"><code class="ac-clip" title="{{::e.endpoint}}">{{::e.endpoint}}</code></div>
        <div class="ac-gc ac-c-exc" role="gridcell"><b ng-if="::e.ui.exc" title="{{::e.exceptionClass}}">{{::e.ui.exc}}</b><span class="ac-faint" ng-if="::!e.ui.exc">HTTP status only</span></div>
        <div class="ac-gc ac-c-msg" role="gridcell"><span class="ac-clip" title="{{::e.message}}">{{::e.message}}</span></div>
        <div class="ac-gc ac-c-user" role="gridcell"><span class="ac-who"><b>{{::e.ui.user}}</b><small ng-if="::e.userName && e.userId">{{::e.userId}}</small></span></div>
        <div class="ac-gc ac-c-screen" role="gridcell"><span class="ac-clip" title="{{::e.screenRoute}}">{{::e.formName}}</span><span class="ac-dash" ng-if="::!e.formName" aria-label="none">&ndash;</span></div>
        <div class="ac-gc ac-c-rep" role="gridcell"><span class="ac-repeat" ng-if="::e.ui.repeat" title="Seen {{::e.repeatCount}} times">&times;{{::e.repeatCount}}</span></div>
       </div>
      </div>
     </div>
    </div>

    <div class="ac-empty" ng-if="loaded && !busy && !rows.length && !error" role="status">
     <span class="ac-empty-ico" aria-hidden="true"><i class="fa fa-check-circle"></i></span>
     <h3>No errors match these filters</h3>
     <p>That is good news - or the date range is too narrow. Try a wider range or clear some filters.</p>
     <button type="button" class="ac-btn" ng-click="resetFilters()"><i class="fa fa-undo" aria-hidden="true"></i><span>Reset filters</span></button>
    </div>
    <div class="ac-error" ng-if="error" role="alert">
     <span class="ac-empty-ico" aria-hidden="true"><i class="fa fa-exclamation-triangle"></i></span>
     <h3>The error log could not be loaded</h3>
     <p ng-bind="error"></p>
     <button type="button" class="ac-btn ac-btn--primary" ng-click="refresh()"><i class="fa fa-refresh" aria-hidden="true"></i><span>Try again</span></button>
    </div>

    <ac-pager ng-if="loaded && rows.length" page="p.page" pages="p.pages" total="p.total" size="p.size" capped="p.capped" on-page="goPage(n)" on-size="setSize(n)"></ac-pager>
   </section>

   <%-- ---------------------------------------------------------------- inspector: docked from 1200px, a drawer below --%>
   <aside class="ac-inspector" id="acInspector" ng-class="{'is-open': sel}" ng-attr-role="{{docked ? 'complementary' : 'dialog'}}" ng-attr-aria-modal="{{docked ? undefined : 'true'}}" aria-label="Error inspector" ng-keydown="inspectorKey($event)">
    <div class="ac-empty ac-empty--insp" ng-if="!sel">
     <span class="ac-empty-ico" aria-hidden="true"><i class="fa fa-search"></i></span>
     <h3>Select an error</h3>
     <p>Click a row, or move with the arrow keys and press Enter, to see its details, the request payload and the stack trace.</p>
    </div>

    <div class="ac-insp-in" ng-if="sel">
     <div class="ac-insp-head">
      <div class="ac-insp-title">
       <span class="ac-badge ac-http ac-http--{{sel.ui.kind}}"><i class="fa {{sel.ui.icon}}" aria-hidden="true"></i>{{sel.httpStatus}}</span>
       <span class="ac-method ac-m-{{sel.ui.methodKey}}" ng-if="sel.ui.method">{{sel.ui.method}}</span>
       <code>{{sel.endpoint}}</code>
      </div>
      <button type="button" id="acInspClose" class="ac-btn ac-btn--icon ac-btn--sm" ng-click="closeInspector()" aria-label="Close the inspector" title="Close (Esc)"><i class="fa fa-times" aria-hidden="true"></i></button>
     </div>
     <div class="ac-insp-sub"><b>{{sel.ui.exc || sel.ui.statusText}}</b> &middot; {{sel.occurredAt}}<span ng-if="sel.ui.repeat"> &middot; seen {{sel.repeatCount}} times</span></div>

     <div class="ac-tabs" role="tablist" aria-label="Inspector sections" ng-keydown="tabKey($event)">
      <button type="button" class="ac-tab" role="tab" id="acTabOverview" aria-selected="{{tab === 'overview'}}" tabindex="{{tab === 'overview' ? 0 : -1}}" ng-class="{'is-active': tab === 'overview'}" ng-click="setTab('overview')">Overview</button>
      <button type="button" class="ac-tab" role="tab" id="acTabRequest" aria-selected="{{tab === 'request'}}" tabindex="{{tab === 'request' ? 0 : -1}}" ng-class="{'is-active': tab === 'request'}" ng-click="setTab('request')">Request</button>
      <button type="button" class="ac-tab" role="tab" id="acTabStack" aria-selected="{{tab === 'stack'}}" tabindex="{{tab === 'stack' ? 0 : -1}}" ng-class="{'is-active': tab === 'stack'}" ng-click="setTab('stack')">Stack trace</button>
     </div>

     <div class="ac-insp-body" role="tabpanel">
      <%-- Overview: the list fields at once, the rest when the full record has arrived --%>
      <dl class="ac-ovr" ng-if="tab === 'overview'">
       <div>
        <dt>Trace ID</dt>
        <dd class="ac-trace"><code>{{sel.traceId}}</code>
         <button type="button" class="ac-btn ac-btn--sm ac-copy" ac-copy="sel.traceId" title="Copy the trace id"><i class="fa fa-copy" aria-hidden="true"></i><span class="ac-copy-t">Copy</span><span class="ac-copy-ok">Copied</span><span class="ac-copy-bad">Failed</span></button>
        </dd>
       </div>
       <div class="ac-two">
        <div><dt>Time</dt><dd>{{sel.occurredAt}}</dd></div>
        <div><dt>Status</dt><dd><span class="ac-badge ac-http ac-http--{{sel.ui.kind}}"><i class="fa {{sel.ui.icon}}" aria-hidden="true"></i>{{sel.httpStatus}}</span> {{sel.ui.statusText}}</dd></div>
        <div><dt>Exception</dt><dd><b ng-if="sel.ui.exc">{{sel.ui.exc}}</b><span class="ac-faint" ng-if="!sel.ui.exc">none &ndash; the response was an HTTP status only</span><code class="ac-faint ac-block" ng-if="sel.exceptionClass">{{sel.exceptionClass}}</code></dd></div>
        <div><dt>Duration</dt><dd>{{sel.ui.duration}}</dd></div>
        <div><dt>Endpoint</dt><dd><span class="ac-method ac-m-{{sel.ui.methodKey}}" ng-if="sel.ui.method">{{sel.ui.method}}</span> <code>{{sel.endpoint}}</code></dd></div>
        <div><dt>Repeat count</dt><dd>{{sel.repeatCount}}</dd></div>
       </div>
       <div>
        <dt>Message</dt>
        <dd><div class="ac-msgbox">{{detail.errorMessage || sel.message}}</div></dd>
       </div>
       <div ng-if="sel.rootCause">
        <dt>Root cause</dt>
        <dd><div class="ac-msgbox ac-msgbox--root">{{sel.rootCause}}</div></dd>
       </div>
       <div class="ac-two">
        <div><dt>User</dt><dd>{{sel.ui.user}}<code class="ac-faint ac-block" ng-if="sel.userName && sel.userId">{{sel.userId}}</code></dd></div>
        <div><dt>IP address</dt><dd><code>{{sel.ipAddress || '-'}}</code></dd></div>
        <div><dt>Browser / OS</dt><dd><span ng-if="detail" title="{{detail.userAgent}}">{{detail.ui.os.text || '-'}}</span><span class="ac-skel ac-skel--line" ng-if="!detail && detailLoading" aria-hidden="true"></span></dd></div>
        <div><dt>Screen</dt><dd>{{sel.formName || '-'}}<code class="ac-faint ac-block" ng-if="sel.screenRoute">{{sel.screenRoute}}</code><code class="ac-faint ac-block" ng-if="detail.screenState">{{detail.screenState}}</code></dd></div>
       </div>
       <div class="ac-two" ng-if="detail">
        <div><dt>Fingerprint</dt><dd><code>{{detail.fingerprint || '-'}}</code></dd></div>
        <div><dt>Tenant / form</dt><dd>{{detail.tenantId || '-'}}<span class="ac-faint" ng-if="detail.formCode"> &middot; {{detail.formCode}}</span></dd></div>
       </div>
       <div class="ac-error ac-error--insp" ng-if="detailError" role="alert">
        <p ng-bind="detailError"></p>
        <button type="button" class="ac-btn ac-btn--sm" ng-click="retryDetail()"><i class="fa fa-refresh" aria-hidden="true"></i><span>Try again</span></button>
       </div>
      </dl>

      <%-- Request: the payload as a JSON tree (built only when this tab is open) --%>
      <div ng-if="tab === 'request'">
       <div class="ac-skel-insp" ng-if="detailLoading && !detail" aria-hidden="true"><div class="ac-skel"></div><div class="ac-skel"></div><div class="ac-skel"></div><div class="ac-skel"></div></div>
       <ac-json-tree data="detail.payload" ng-if="detail.payload"></ac-json-tree>
       <p class="ac-note" ng-if="detail && !detail.payload">No request payload was recorded for this error.</p>
       <p class="ac-note ac-bad" ng-if="detailError" ng-bind="detailError"></p>
      </div>

      <%-- Stack trace: highlighted, application frames marked --%>
      <div ng-if="tab === 'stack'">
       <div class="ac-skel-insp" ng-if="detailLoading && !detail" aria-hidden="true"><div class="ac-skel"></div><div class="ac-skel"></div><div class="ac-skel"></div><div class="ac-skel"></div></div>
       <ac-stack-trace trace="detail.stackTrace" packages="detail.appPackages" ng-if="detail.stackTrace"></ac-stack-trace>
       <p class="ac-note" ng-if="detail && !detail.stackTrace">No stack trace was captured &ndash; this response was an HTTP status without an exception.</p>
       <p class="ac-note ac-bad" ng-if="detailError" ng-bind="detailError"></p>
      </div>
     </div>
    </div>
   </aside>
  </div>
  <div class="ac-backdrop" ng-if="!docked && sel" ng-click="closeInspector()" aria-hidden="true"></div>
 </div>
</div>
