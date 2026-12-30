<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%-- 2-Nov-2026: Audit Log console (activityLogCtrl.js, css/audit-console.css, kit: auditConsoleKit.js). Three views behind one segmented control - Table (filters, stat tiles, server paged / sorted grid,
     row details, live tail, Excel), User Timeline (sessions of one user as a chain of screens with the events that happened on them) and Flow chart (the same sessions as an SVG snake).
     Log data is hostile text: everything is bound with {{ }} / ng-bind (escaped), never ng-bind-html. The whole console carries .no-audit: its own clicks are not audited. --%>
<div class="breadcrumb-wrapper ac-page">
 <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
  <div class="row m-n">
   <div class="col-md-12 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
    <state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs>
   </div>
  </div>
 </div>
 <input type="hidden" value="${form_code}" id="form_code_id">

 <div class="ac-root no-audit" ac-root data-theme="{{theme}}" data-screen="activity">
  <div class="ac-live ac-sr" role="status" aria-live="polite"></div>

  <header class="ac-head">
   <div class="ac-head-main">
    <span class="ac-head-ico" aria-hidden="true"><i class="fa fa-history"></i></span>
    <div class="ac-head-txt">
     <h1 class="ac-title">Audit Log</h1>
     <p class="ac-sub">Every sign-in, screen, click and save &ndash; who did what, where and when.</p>
    </div>
   </div>
   <div class="ac-head-tools">
    <div class="ac-seg" role="tablist" aria-label="Audit log view">
     <button type="button" class="ac-seg-btn" role="tab" aria-selected="{{view === 'table'}}" ng-class="{'is-active': view === 'table'}" ng-click="setView('table')"><i class="fa fa-table" aria-hidden="true"></i><span>Table</span></button>
     <button type="button" class="ac-seg-btn" role="tab" aria-selected="{{view === 'timeline'}}" ng-class="{'is-active': view === 'timeline'}" ng-click="setView('timeline')"><i class="fa fa-clock-o" aria-hidden="true"></i><span>User Timeline</span></button>
     <button type="button" class="ac-seg-btn" role="tab" aria-selected="{{view === 'flow'}}" ng-class="{'is-active': view === 'flow'}" ng-click="setView('flow')"><i class="fa fa-sitemap" aria-hidden="true"></i><span>Flow Chart</span></button>
    </div>
    <button type="button" class="ac-btn ac-btn--icon" ng-click="toggleTheme()" ng-attr-aria-label="{{theme === 'dark' ? 'Switch to the light theme' : 'Switch to the dark theme'}}"
     ng-attr-title="{{theme === 'dark' ? 'Light theme' : 'Dark theme'}}"><i class="fa" ng-class="theme === 'dark' ? 'fa-sun-o' : 'fa-moon-o'" aria-hidden="true"></i></button>
   </div>
  </header>

  <%-- ------------------------------------------------------------------ filters (the table-only fields are hidden on the other two views) --%>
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
    <div class="ac-field ac-s3">
     <span class="ac-label" id="acRangeLbl">Quick range</span>
     <div class="ac-chips" role="group" aria-labelledby="acRangeLbl">
      <button type="button" class="ac-chip" ng-class="{'is-on': range === 'today'}" aria-pressed="{{range === 'today'}}" ng-click="quick('today')">Today</button>
      <button type="button" class="ac-chip" ng-class="{'is-on': range === 'yesterday'}" aria-pressed="{{range === 'yesterday'}}" ng-click="quick('yesterday')">Yesterday</button>
      <button type="button" class="ac-chip" ng-class="{'is-on': range === '7'}" aria-pressed="{{range === '7'}}" ng-click="quick('7')">7 days</button>
      <button type="button" class="ac-chip" ng-class="{'is-on': range === '30'}" aria-pressed="{{range === '30'}}" ng-click="quick('30')">30 days</button>
     </div>
    </div>
    <div class="ac-field ac-s3">
     <label for="acUser">User</label>
     <select id="acUser" class="ac-select" ng-model="f.userId" ng-options="u.id as u.label for u in users" ng-change="onUser()">
      <option value="">All users</option>
     </select>
    </div>
    <div class="ac-field ac-s2 ac-only-table" ng-show="view === 'table'">
     <label for="acStatus">Status</label>
     <select id="acStatus" class="ac-select" ng-model="f.status" ng-change="apply()">
      <option value="">Any status</option>
      <option value="SUCCESS">Success</option>
      <option value="FAILED">Failed</option>
     </select>
    </div>
    <div class="ac-field ac-s6 ac-only-table" ng-show="view === 'table'">
     <span class="ac-label" id="acTypeLbl">Event type</span>
     <div class="ac-chips" role="group" aria-labelledby="acTypeLbl">
      <button type="button" class="ac-chip" ng-class="{'is-on': !typesCount}" aria-pressed="{{!typesCount}}" ng-click="clearTypes()">All</button>
      <button type="button" class="ac-chip ac-tone-{{::t.tone}}" ng-repeat="t in typeList track by t.key" ng-class="{'is-on': f.types[t.key]}" aria-pressed="{{!!f.types[t.key]}}" ng-click="toggleType(t.key)"><i class="fa {{::t.icon}}" aria-hidden="true"></i>{{::t.label}}</button>
     </div>
    </div>
    <div class="ac-field ac-s2 ac-only-table" ng-show="view === 'table'">
     <label for="acAction">Action</label>
     <select id="acAction" class="ac-select" ng-model="f.action" ng-change="apply()">
      <option value="">Any action</option>
      <option ng-repeat="a in actionList track by a" value="{{::a}}" ng-bind="::a"></option>
     </select>
    </div>
    <div class="ac-field ac-s2 ac-only-table" ng-show="view === 'table'">
     <label for="acScreen">Screen</label>
     <input id="acScreen" type="text" class="ac-input" placeholder="e.g. DA Invoice" ng-model="f.formName" ng-model-options="{debounce: 300}" ng-change="apply()" autocomplete="off">
    </div>
    <div class="ac-field ac-s2 ac-only-table" ng-show="view === 'table'">
     <label for="acRecord">Record No</label>
     <input id="acRecord" type="text" class="ac-input ac-mono" placeholder="e.g. MAREXPDA26" ng-model="f.recordKey" ng-model-options="{debounce: 300}" ng-change="apply()" autocomplete="off">
    </div>
   </div>
   <div class="ac-fbar">
    <span class="ac-fnote" ng-if="dateError" role="alert"><i class="fa fa-exclamation-triangle" aria-hidden="true"></i> <span ng-bind="dateError"></span></span>
    <span class="ac-fnote ac-fnote--muted" ng-if="!dateError"><b ng-bind="activeFilters"></b> filter{{activeFilters === 1 ? '' : 's'}} active</span>
    <button type="button" class="ac-link" ng-click="resetFilters()" ng-disabled="!activeFilters && range === 'today'"><i class="fa fa-undo" aria-hidden="true"></i> Reset filters</button>
   </div>
  </section>

  <%-- ------------------------------------------------------------------ stat tiles (table view) --%>
  <section class="ac-stats" ng-if="view === 'table'" aria-label="Summary of the filtered events">
   <button type="button" class="ac-stat ac-tone-{{::t.tone}}" ng-repeat="t in tiles track by t.key" ng-click="tileClick(t)" ng-attr-aria-label="{{t.label}}: {{stats ? t.value : 'loading'}}. {{t.hint}}" title="{{t.hint}}">
    <span class="ac-stat-ico" aria-hidden="true"><i class="fa {{::t.icon}}"></i></span>
    <span class="ac-stat-body">
     <span class="ac-stat-num" ng-if="stats" ng-bind="t.value"></span>
     <span class="ac-skel ac-skel--num" ng-if="!stats" aria-hidden="true"></span>
     <span class="ac-stat-lbl" ng-bind="::t.label"></span>
    </span>
   </button>
  </section>

  <%-- ================================================================== TABLE --%>
  <section class="ac-card ac-tablecard" ac-measure ng-if="view === 'table'" role="tabpanel" aria-label="Audit events">
   <div class="ac-card-head">
    <div class="ac-card-title"><h2>Activity</h2><span class="ac-count" ng-bind="countText"></span></div>
    <div class="ac-search ac-headsearch">
     <i class="fa fa-search" aria-hidden="true"></i>
     <input id="acSearch" type="search" class="ac-input" placeholder="Search user, screen, record, remarks, endpoint or IP" aria-label="Search the audit log" ng-model="f.q" ng-model-options="{debounce: 300}" ng-change="apply()" autocomplete="off">
    </div>
    <div class="ac-card-tools">
     <label class="ac-sortsel">
      <span>Sort</span>
      <select class="ac-select" ng-model="p.sort" ng-options="c.key as c.label for c in columns" ng-change="resort()" aria-label="Sort by"></select>
     </label>
     <button type="button" class="ac-switch" role="switch" aria-checked="{{live}}" ng-class="{'is-on': live}" ng-click="toggleLive()" title="Reload the newest page every 10 seconds">
      <span class="ac-switch-dot" aria-hidden="true"></span><span class="ac-switch-lbl">Live tail</span>
     </button>
     <button type="button" class="ac-btn" ng-click="refresh()" ng-disabled="busy"><i class="fa fa-refresh" ng-class="{'fa-spin': busy}" aria-hidden="true"></i><span>Refresh</span></button>
     <%-- The Error Log has no menu row of its own: this button is the only way in. --%>
     <a class="ac-btn" ui-sref="app.master.auditlog.errorlog" title="Open the Error Log"><i class="fa fa-exclamation-triangle" aria-hidden="true"></i><span>Error Log</span></a>
     <%-- 3-Nov-2026: the kit wraps this in <security:authorize access="hasRole('${form_code}_${export}')">.
          Taken off with the server-side screen right (see AuditAccess): this console is the
          administrator's own screen, and leaving the tag would hide Export whenever ${form_code}
          does not resolve - which it does not while the menu row names a different page. --%>
     <button type="button" class="ac-btn ac-btn--primary" ng-click="exportXlsx()" ng-disabled="exporting || !rows.length"><i class="fa" ng-class="exporting ? 'fa-spinner fa-spin' : 'fa-file-excel-o'" aria-hidden="true"></i><span>Export</span></button>
    </div>
   </div>
   <div class="ac-progress" ng-class="{'is-on': busy && loaded}" aria-hidden="true"></div>

   <div class="ac-gridwrap" id="acGridWrap" ng-if="!error">
    <div class="ac-grid ac-audit" role="table" aria-label="Audit events" aria-busy="{{busy}}">
     <div class="ac-gh" role="row">
      <div class="ac-gc ac-c-chev" role="columnheader"><span class="ac-sr">Details</span></div>
      <div class="ac-gc ac-c-time ac-sortable" role="columnheader" tabindex="0" aria-sort="{{ariaSort('dateTime')}}" ng-click="sortBy('dateTime')" ng-keydown="sortKey($event, 'dateTime')">Time<i class="fa" ng-class="sortIcon('dateTime')" aria-hidden="true"></i></div>
      <div class="ac-gc ac-c-user ac-sortable" role="columnheader" tabindex="0" aria-sort="{{ariaSort('userId')}}" ng-click="sortBy('userId')" ng-keydown="sortKey($event, 'userId')">User<i class="fa" ng-class="sortIcon('userId')" aria-hidden="true"></i></div>
      <div class="ac-gc ac-c-event ac-sortable" role="columnheader" tabindex="0" aria-sort="{{ariaSort('eventType')}}" ng-click="sortBy('eventType')" ng-keydown="sortKey($event, 'eventType')">Event<i class="fa" ng-class="sortIcon('eventType')" aria-hidden="true"></i></div>
      <div class="ac-gc ac-c-action ac-sortable" role="columnheader" tabindex="0" aria-sort="{{ariaSort('action')}}" ng-click="sortBy('action')" ng-keydown="sortKey($event, 'action')">Action<i class="fa" ng-class="sortIcon('action')" aria-hidden="true"></i></div>
      <div class="ac-gc ac-c-screen ac-sortable" role="columnheader" tabindex="0" aria-sort="{{ariaSort('formName')}}" ng-click="sortBy('formName')" ng-keydown="sortKey($event, 'formName')">Screen<i class="fa" ng-class="sortIcon('formName')" aria-hidden="true"></i></div>
      <div class="ac-gc ac-c-record ac-sortable" role="columnheader" tabindex="0" aria-sort="{{ariaSort('recordKey')}}" ng-click="sortBy('recordKey')" ng-keydown="sortKey($event, 'recordKey')">Record<i class="fa" ng-class="sortIcon('recordKey')" aria-hidden="true"></i></div>
      <div class="ac-gc ac-c-what" role="columnheader">Detail</div>
      <div class="ac-gc ac-c-status ac-sortable" role="columnheader" tabindex="0" aria-sort="{{ariaSort('status')}}" ng-click="sortBy('status')" ng-keydown="sortKey($event, 'status')">Status<i class="fa" ng-class="sortIcon('status')" aria-hidden="true"></i></div>
      <div class="ac-gc ac-c-ip ac-sortable" role="columnheader" tabindex="0" aria-sort="{{ariaSort('ipAddress')}}" ng-click="sortBy('ipAddress')" ng-keydown="sortKey($event, 'ipAddress')">IP<i class="fa" ng-class="sortIcon('ipAddress')" aria-hidden="true"></i></div>
     </div>

     <div class="ac-gbody" role="rowgroup" ng-class="{'is-stale': busy && loaded}">
      <div class="ac-skelrows" ng-if="!loaded && busy" aria-hidden="true">
       <div class="ac-gr ac-gr--skel" ng-repeat="n in skelRows track by $index"><div class="ac-skel"></div><div class="ac-skel"></div><div class="ac-skel"></div><div class="ac-skel"></div></div>
      </div>

      <div class="ac-gr" ng-repeat-start="r in rows track by r.id" role="row" tabindex="0" aria-expanded="{{openId === r.id}}"
       ng-class="{'is-open': openId === r.id, 'is-failed': r.ui.failed, 'is-new': r.ui.fresh}" ng-click="toggleRow(r)" ng-keydown="rowKey($event, r)">
       <div class="ac-gc ac-c-chev" role="cell"><i class="fa fa-angle-right" aria-hidden="true"></i></div>
       <div class="ac-gc ac-c-time" role="cell"><b class="ac-time">{{::r.ui.time}}</b><small>{{::r.ui.date}}</small></div>
       <div class="ac-gc ac-c-user" role="cell"><span class="ac-av ac-hue-{{::r.ui.hue}}" aria-hidden="true">{{::r.ui.initials}}</span><span class="ac-who"><b>{{::r.ui.user}}</b><small ng-if="::r.userId && r.userId !== r.ui.user">{{::r.userId}}</small></span></div>
       <div class="ac-gc ac-c-event" role="cell"><span class="ac-badge ac-tone-{{::r.ui.meta.tone}}"><i class="fa {{::r.ui.meta.icon}}" aria-hidden="true"></i>{{::r.ui.meta.label}}</span></div>
       <div class="ac-gc ac-c-action" role="cell"><span class="ac-pill" ng-if="::r.ui.action">{{::r.ui.action}}</span><span class="ac-dash" ng-if="::!r.ui.action" aria-label="none">&ndash;</span></div>
       <div class="ac-gc ac-c-screen" role="cell"><span class="ac-clip" title="{{::r.ui.screen}}">{{::r.ui.screen}}</span><span class="ac-dash" ng-if="::!r.ui.screen" aria-label="none">&ndash;</span></div>
       <div class="ac-gc ac-c-record" role="cell"><code class="ac-clip" title="{{::r.recordKey}}" ng-if="::r.recordKey">{{::r.recordKey}}</code><span class="ac-dash" ng-if="::!r.recordKey" aria-label="none">&ndash;</span></div>
       <div class="ac-gc ac-c-what" role="cell"><span class="ac-clip" title="{{::r.ui.what}}">{{::r.ui.what}}</span></div>
       <div class="ac-gc ac-c-status" role="cell">
        <span class="ac-badge ac-tone-bad" ng-if="::r.ui.failed"><i class="fa fa-times-circle" aria-hidden="true"></i>Failed</span>
        <span class="ac-badge ac-tone-ok" ng-if="::(!r.ui.failed && r.eventType === 'WRITE')"><i class="fa fa-check-circle" aria-hidden="true"></i>Success</span>
        <span class="ac-okdot" ng-if="::(!r.ui.failed && r.eventType !== 'WRITE')" title="Success"><i class="fa fa-check" aria-hidden="true"></i><span class="ac-sr">Success</span></span>
       </div>
       <div class="ac-gc ac-c-ip" role="cell"><code>{{::r.ipAddress}}</code></div>
      </div>
      <div class="ac-detail" ng-repeat-end ng-if="openId === r.id" role="row">
       <div class="ac-detail-in" role="cell">
        <dl class="ac-facts">
         <div ng-if="r.endpoint"><dt>Endpoint</dt><dd><span class="ac-method">{{r.httpMethod}}</span> <code>{{r.endpoint}}</code></dd></div>
         <div><dt>Screen route</dt><dd><code>{{r.screenRoute || '-'}}</code></dd></div>
         <div><dt>Screen state</dt><dd><code>{{r.screenState || '-'}}</code><span class="ac-faint" ng-if="r.formCode"> &middot; form {{r.formCode}}</span></dd></div>
         <div><dt>Browser</dt><dd><span title="{{r.userAgent}}">{{r.ui.os.text || '-'}}</span></dd></div>
         <div><dt>IP address</dt><dd><code>{{r.ipAddress}}</code><span class="ac-faint" ng-if="r.forwardedFor"> &middot; forwarded for <code>{{r.forwardedFor}}</code></span></dd></div>
         <div><dt>Session</dt><dd><code>{{r.sessionRef || '-'}}</code></dd></div>
         <div ng-if="r.ui.duration"><dt>{{r.ui.durationLabel}}</dt><dd>{{r.ui.duration}}</dd></div>
         <div ng-if="r.remarks" class="ac-wide"><dt>Remarks</dt><dd class="ac-pre">{{r.remarks}}</dd></div>
        </dl>
        <div class="ac-detail-act">
         <button type="button" class="ac-btn ac-btn--sm" ng-if="::r.ui.hasUser" ng-click="openTimeline(r.userId)"><i class="fa fa-clock-o" aria-hidden="true"></i><span>Timeline of {{r.ui.user}}</span></button>
         <button type="button" class="ac-btn ac-btn--sm" ng-if="r.recordKey" ng-click="filterRecord(r.recordKey)"><i class="fa fa-filter" aria-hidden="true"></i><span>Only {{r.recordKey}}</span></button>
         <button type="button" class="ac-btn ac-btn--sm ac-copy" ac-copy="rowJson(r)"><i class="fa fa-copy" aria-hidden="true"></i><span class="ac-copy-t">Copy row JSON</span><span class="ac-copy-ok">Copied</span><span class="ac-copy-bad">Copy failed</span></button>
        </div>
       </div>
      </div>
     </div>
    </div>
   </div>

   <div class="ac-empty" ng-if="loaded && !busy && !rows.length && !error" role="status">
    <span class="ac-empty-ico" aria-hidden="true"><i class="fa fa-inbox"></i></span>
    <h3>No events match these filters</h3>
    <p>Try a wider date range or clear some filters.</p>
    <button type="button" class="ac-btn" ng-click="resetFilters()"><i class="fa fa-undo" aria-hidden="true"></i><span>Reset filters</span></button>
   </div>
   <div class="ac-error" ng-if="error" role="alert">
    <span class="ac-empty-ico" aria-hidden="true"><i class="fa fa-exclamation-triangle"></i></span>
    <h3>The audit log could not be loaded</h3>
    <p ng-bind="error"></p>
    <button type="button" class="ac-btn ac-btn--primary" ng-click="refresh()"><i class="fa fa-refresh" aria-hidden="true"></i><span>Try again</span></button>
   </div>

   <ac-pager ng-if="loaded && rows.length" page="p.page" pages="p.pages" total="p.total" size="p.size" capped="p.capped" on-page="goPage(n)" on-size="setSize(n)"></ac-pager>
  </section>

  <%-- ================================================================== TIMELINE + FLOW (one request, two drawings) --%>
  <section class="ac-card ac-tlcard" ng-if="view !== 'table'" role="tabpanel" aria-label="{{view === 'flow' ? 'Flow chart' : 'User timeline'}}">
   <div class="ac-card-head">
    <div class="ac-card-title"><h2 ng-bind="view === 'flow' ? 'Flow chart' : 'User timeline'"></h2><span class="ac-count" ng-bind="tl.countText"></span></div>
    <div class="ac-card-tools" ng-if="tl.sessions.length">
     <button type="button" class="ac-btn ac-btn--sm" ng-click="tlOrderToggle()"><i class="fa" ng-class="tl.newestFirst ? 'fa-sort-amount-desc' : 'fa-sort-amount-asc'" aria-hidden="true"></i><span ng-bind="tl.newestFirst ? 'Newest first' : 'Oldest first'"></span></button>
     <button type="button" class="ac-btn ac-btn--sm" ng-click="expandSessions(true)"><i class="fa fa-expand" aria-hidden="true"></i><span>Expand all</span></button>
     <button type="button" class="ac-btn ac-btn--sm" ng-click="expandSessions(false)"><i class="fa fa-compress" aria-hidden="true"></i><span>Collapse all</span></button>
    </div>
   </div>
   <div class="ac-progress" ng-class="{'is-on': tl.loading}" aria-hidden="true"></div>

   <div class="ac-pick" ng-if="!tl.userId && !tl.loading">
    <span class="ac-empty-ico" aria-hidden="true"><i class="fa fa-user"></i></span>
    <h3>Pick a user</h3>
    <p>Choose a user above, or one of the busiest users in this date range.</p>
    <div class="ac-pickgrid">
     <button type="button" class="ac-usercard" ng-repeat="u in topUsers track by u.id" ng-click="pickUser(u.id)">
      <span class="ac-av ac-hue-{{::hue(u.id)}}" aria-hidden="true">{{::initials(u.name)}}</span>
      <span class="ac-who"><b>{{::u.name}}</b><small>{{::u.id}} &middot; {{u.events}} events</small></span>
     </button>
    </div>
    <p class="ac-faint" ng-if="!users.length">No user has activity in this date range.</p>
   </div>

   <div class="ac-tlskel" ng-if="tl.loading && !tl.sessions.length" aria-hidden="true"><div class="ac-skel ac-skel--block"></div><div class="ac-skel ac-skel--block"></div></div>

   <div class="ac-error" ng-if="tl.error" role="alert">
    <span class="ac-empty-ico" aria-hidden="true"><i class="fa fa-exclamation-triangle"></i></span>
    <h3>The timeline could not be loaded</h3>
    <p ng-bind="tl.error"></p>
    <button type="button" class="ac-btn ac-btn--primary" ng-click="loadTimeline(true)"><i class="fa fa-refresh" aria-hidden="true"></i><span>Try again</span></button>
   </div>

   <div class="ac-empty" ng-if="tl.userId && !tl.loading && !tl.error && !tl.sessions.length" role="status">
    <span class="ac-empty-ico" aria-hidden="true"><i class="fa fa-inbox"></i></span>
    <h3>No activity for {{tl.userName}} in this range</h3>
    <p>Choose another date range or user.</p>
   </div>

   <div class="ac-tlbody" ng-if="tl.sessions.length">
    <div class="ac-tlhead">
     <div class="ac-userbox">
      <span class="ac-av ac-av--lg ac-hue-{{tl.hue}}" aria-hidden="true">{{tl.initials}}</span>
      <div class="ac-who"><b ng-bind="tl.userName"></b><small>{{tl.userId}} &middot; {{f.dateFrom}} &ndash; {{f.dateTo}}</small></div>
     </div>
     <dl class="ac-kpis">
      <div><dt>Sessions</dt><dd ng-bind="tl.summary.total.sessions"></dd></div>
      <div><dt>Events</dt><dd ng-bind="num(tl.summary.total.events)"></dd></div>
      <div><dt>Saves</dt><dd ng-bind="tl.summary.total.writes"></dd></div>
      <div><dt>Failed</dt><dd ng-class="{'is-bad': tl.summary.total.failed}" ng-bind="tl.summary.total.failed"></dd></div>
      <div><dt>Time on system</dt><dd ng-bind="duration(tl.summary.total.ms)"></dd></div>
     </dl>
    </div>
    <div class="ac-notice" ng-if="tl.truncated" role="status"><i class="fa fa-info-circle" aria-hidden="true"></i> Only the first {{num(tl.limit)}} events of this range are shown &ndash; narrow the date range for the rest.</div>

    <div class="ac-topscreens" ng-if="view === 'timeline' && tl.summary.screens.length">
     <h3>Most used screens</h3>
     <ul>
      <li ng-repeat="sc in tl.summary.screens | limitTo: 8 track by sc.key">
       <span class="ac-bar-lbl" title="{{sc.name}}">{{sc.name}}</span>
       <span class="ac-bar" aria-hidden="true"><i ng-style="{width: (sc.visits / tl.summary.maxVisits * 100) + '%'}"></i></span>
       <span class="ac-bar-val"><b>{{sc.visits}}</b> visit{{sc.visits === 1 ? '' : 's'}} &middot; {{duration(sc.ms)}}<span ng-if="sc.failed" class="ac-bad"> &middot; {{sc.failed}} failed</span></span>
      </li>
     </ul>
    </div>

    <div class="ac-legend" ng-if="view === 'flow'" aria-label="Legend">
     <span><i class="ac-lg ac-lg--login"></i>Login</span><span><i class="ac-lg ac-lg--screen"></i>Screen</span><span><i class="ac-lg ac-lg--logout"></i>Logout</span>
     <span><i class="ac-lg ac-lg--saved"></i>Saved here</span><span><i class="ac-lg ac-lg--failed"></i>Failed</span><span><i class="ac-lg ac-lg--repeat">#2</i>Repeat visit</span>
    </div>

    <article class="ac-session" ng-repeat="s in tl.shown track by s.id" ng-class="{'is-open': s.open}">
     <header class="ac-session-head" role="button" tabindex="0" aria-expanded="{{s.open}}" ng-click="s.open = !s.open" ng-keydown="sessionKey($event, s)">
      <i class="fa fa-angle-right ac-session-caret" aria-hidden="true"></i>
      <span class="ac-session-no">Session {{s.no}}</span>
      <span class="ac-session-when">{{s.startText}} <i class="fa fa-long-arrow-right" aria-hidden="true"></i> {{s.endClock}}</span>
      <span class="ac-session-dur"><i class="fa fa-clock-o" aria-hidden="true"></i> {{duration(s.duration)}}</span>
      <span class="ac-session-ip" title="{{s.ua.text}}"><i class="fa fa-desktop" aria-hidden="true"></i> {{s.ip || '-'}}<span ng-if="s.ua.text"> &middot; {{s.ua.text}}</span></span>
      <span class="ac-session-tags">
       <span class="ac-badge ac-tone-view" title="Screens visited">{{s.counts.views}} screen{{s.counts.views === 1 ? '' : 's'}}</span>
       <span class="ac-badge ac-tone-write" ng-if="s.counts.writes">{{s.counts.writes}} save{{s.counts.writes === 1 ? '' : 's'}}</span>
       <span class="ac-badge ac-tone-bad" ng-if="s.counts.failed"><i class="fa fa-times-circle" aria-hidden="true"></i>{{s.counts.failed}} failed</span>
       <span class="ac-badge ac-tone-bad" ng-if="s.signInFailed"><i class="fa fa-lock" aria-hidden="true"></i>Sign-in failed</span>
       <span class="ac-badge ac-tone-warn" ng-if="!s.hasLogout && !s.signInFailed"><i class="fa fa-exclamation-circle" aria-hidden="true"></i>No logout recorded</span>
      </span>
     </header>

     <%-- timeline: the chain of steps --%>
     <ol class="ac-chain" ng-if="s.open && view === 'timeline'">
      <li class="ac-step ac-step--{{::st.kind}}" ng-repeat="st in s.stepsShown track by $index" ng-class="{'is-failed': st.failed, 'is-saved': st.saved && !st.failed}">
       <span class="ac-dot" aria-hidden="true"><i class="fa {{::st.icon}}"></i></span>
       <div class="ac-step-main">
        <div class="ac-step-line">
         <b class="ac-step-name">{{::st.name}}</b>
         <span class="ac-repeat" ng-if="::st.visit > 1" title="Visit number {{::st.visit}} of this screen in this session">&#35;{{::st.visit}}</span>
         <span class="ac-step-time">{{::st.time}}</span>
         <span class="ac-step-spent" ng-if="::st.kind === 'screen'" title="Time spent on this screen">{{st.open ? 'last screen' : duration(st.ms)}}</span>
         <span class="ac-step-ip" ng-if="::st.kind === 'login' && s.ip">from {{s.ip}}</span>
         <code class="ac-step-rec" ng-if="::st.recordKey" title="Record">{{::st.recordKey}}</code>
        </div>
        <div class="ac-evs" ng-if="::st.events.length">
         <span class="ac-ev ac-tone-{{::e.ui.meta.tone}}" ng-class="{'is-failed': e.ui.failed}" ng-repeat="e in st.evShown track by e.id" title="{{::e.ui.tip}}">
          <i class="fa {{::e.ui.failed ? 'fa-times-circle' : e.ui.meta.icon}}" aria-hidden="true"></i>
          <span class="ac-ev-t">{{::e.ui.chip}}</span><span class="ac-sr">{{::e.ui.failed ? ' (failed)' : ''}}</span>
         </span>
         <button type="button" class="ac-ev ac-ev--more" ng-if="st.events.length > st.evShown.length" ng-click="moreEvents(st)">+{{st.events.length - st.evShown.length}} more</button>
        </div>
       </div>
      </li>
      <li class="ac-step ac-step--more" ng-if="s.steps.length > s.stepsShown.length"><button type="button" class="ac-btn ac-btn--sm" ng-click="moreSteps(s)">Show all {{s.steps.length}} steps</button></li>
     </ol>

     <%-- flow: the SVG snake --%>
     <div class="ac-flowwrap" ng-if="s.open && view === 'flow'"><ac-flow-chart session="s"></ac-flow-chart></div>
    </article>
   </div>
  </section>
 </div>
</div>
