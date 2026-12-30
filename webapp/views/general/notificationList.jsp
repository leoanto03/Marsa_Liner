<%--
  Notifications screen.

  One row per DRAFT, not per event. A draft that was submitted, approved at level 1 and
  then posted raised three notifications; showing three rows made this a log rather than a
  work list, so they roll into one row that moves through its stages. The stage columns
  and the row colour say where it stands; the count badge says how many events are behind
  it. Clicking a row opens that draft's approval popup.
--%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.cbp-ntf-toolbar{padding:12px 15px;background:#dfe6ef;border-bottom:1px solid #c6d0dc;}
.cbp-ntf-toolbar .form-control{display:inline-block;}
.cbp-ntf-toolbar .cbp-ntf-filter{width:170px;margin-right:6px;vertical-align:middle;}
.cbp-ntf-row{cursor:pointer;}
/* Unread carries the same red cue as the header bell, so the two agree at a glance. */
.cbp-ntf-dot{display:inline-block;width:9px;height:9px;border-radius:50%;background:#e02f28;}
.cbp-ntf-dot-read{background:#d5dbe1;}
.cbp-ntf-unread td{font-weight:600;}
.cbp-ntf-count{display:inline-block;min-width:20px;padding:1px 7px;margin-right:4px;border-radius:9px;
               background:#e02f28;color:#fff;font-size:11px;font-weight:700;}
.cbp-ntf-when{white-space:nowrap;color:#5b6b7b;}
.cbp-ntf-who{white-space:nowrap;color:#5b6b7b;}
.cbp-ntf-empty{padding:26px;text-align:center;color:#8d99a6;font-style:italic;}
.cbp-ntf-draft{white-space:nowrap;font-weight:700;}
.cbp-ntf-events{display:inline-block;padding:0 6px;margin-left:5px;border-radius:9px;
                background:#c6d0dc;color:#33475b;font-size:10px;font-weight:700;}

/*
  One colour per stage, used on the left edge of the row and on the stage badge, so the
  same cue reads whether you scan the bar or the label. Tints are kept pale: the row still
  has to be readable, and unread already owns bold plus the red dot.
*/
.cbp-stage{display:inline-block;padding:2px 8px;border-radius:3px;font-size:11px;
           font-weight:700;white-space:nowrap;color:#fff;}
.cbp-row-AWAITING1{background:#fdf6e3;}
.cbp-row-AWAITING1 td:first-child{box-shadow:inset 4px 0 0 #d9a406;}
.cbp-stage-AWAITING1{background:#d9a406;}
.cbp-row-AWAITING2{background:#eaf2fb;}
.cbp-row-AWAITING2 td:first-child{box-shadow:inset 4px 0 0 #2f7ed8;}
.cbp-stage-AWAITING2{background:#2f7ed8;}
.cbp-row-APPROVED{background:#eaf7ee;}
.cbp-row-APPROVED td:first-child{box-shadow:inset 4px 0 0 #2f9e51;}
.cbp-stage-APPROVED{background:#2f9e51;}
.cbp-row-REJECTED{background:#fdeceb;}
.cbp-row-REJECTED td:first-child{box-shadow:inset 4px 0 0 #e02f28;}
.cbp-stage-REJECTED{background:#e02f28;}
.cbp-row-REMOVED{background:#f2f4f6;color:#8d99a6;}
.cbp-row-REMOVED td:first-child{box-shadow:inset 4px 0 0 #a4b0bd;}
.cbp-stage-REMOVED{background:#a4b0bd;}

.cbp-lvl{white-space:nowrap;font-size:11px;}
.cbp-lvl-name{font-weight:600;}
.cbp-lvl-dt{color:#7c8b9a;}
.cbp-lvl-wait{color:#a4b0bd;font-style:italic;}
</style>

<div class="wrapper-md" ng-controller="cbpNotificationListCtrl">
 <div class="panel panel-default panel-default-list">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li><a>Notifications</a></li>
   </ol>
  </div>

  <div class="panel panel-default">
   <div class="cbp-ntf-toolbar">
    <div class="input-group" style="display:inline-table;vertical-align:middle;width:240px;">
     <span class="input-group-addon"><i class="fa fa-search"></i></span>
     <input type="text" class="form-control input-sm" placeholder="Search"
            ng-model="searchText">
    </div>

    <select class="form-control input-sm cbp-ntf-filter" ng-model="filter.stage"
            ng-options="opt.id as opt.text for opt in stageOptions"></select>

    <select class="form-control input-sm cbp-ntf-filter" ng-model="filter.paymentType"
            ng-options="opt.id as opt.text for opt in moduleOptions"></select>

    <select class="form-control input-sm cbp-ntf-filter" ng-model="filter.read"
            ng-options="opt.id as opt.text for opt in readOptions"></select>

    <button class="btn btn-default btn-sm" type="button" ng-click="clearFilters()"
            ng-if="filtersActive()">
     <i class="fa fa-times"></i> Clear
    </button>

    <button class="btn btn-primary btn-sm" type="button" ng-click="markAllAsRead()"
            ng-disabled="unreadRowCount() == 0">
     <i class="fa fa-check-square-o"></i> Mark all as Read
    </button>

    <span class="pull-right" style="line-height:30px;">
     <span class="cbp-ntf-count" ng-if="unreadRowCount() > 0">{{unreadRowCount()}}</span>
     <span ng-if="unreadRowCount() > 0">unread</span>
     <span ng-if="unreadRowCount() == 0">No unread</span>
     of {{notifications.length}}
     <span ng-if="filtersActive()">&nbsp;&middot;&nbsp;showing {{visibleRows().length}}</span>
    </span>
   </div>

   <div class="panel-body">
    <div class="cbp-ntf-empty" ng-if="loading">Loading notifications...</div>

    <div class="table-responsive" ng-if="!loading">
     <table class="table table-striped table-bordered table-hover dataTable no-footer" width="100%">
      <thead class="dataTables-Main-Head">
       <tr>
        <th class="width_1"></th>
        <th class="width_10">Voucher</th>
        <th class="width_10">Raised On</th>
        <th class="width_12">Raised By</th>
        <th class="width_12 text-center">Stage</th>
        <th class="width_12">Level 1</th>
        <th class="width_12">Level 2</th>
        <th>Latest Update</th>
        <th class="width_7 text-center">Action</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr class="cbp-ntf-row"
           ng-class="['cbp-row-' + row.stage, {'cbp-ntf-unread': row.isRead != 'Y'}]"
           ng-repeat="row in notifications | filter:matchesFilters"
           ng-click="openNotification(row)">
        <td class="width_1 text-center">
         <span class="cbp-ntf-dot" ng-class="{'cbp-ntf-dot-read': row.isRead == 'Y'}"></span>
        </td>
        <td class="cbp-ntf-draft">
         {{row.draftNo}}
         <span class="cbp-ntf-events" ng-if="row.eventCount > 1"
               title="{{row.eventCount}} updates on this voucher">{{row.eventCount}}</span>
         <div class="cbp-lvl-dt" ng-if="row.voucherNo">{{row.voucherNo}}</div>
        </td>
        <td class="cbp-ntf-when">{{row.createdDt}}</td>
        <td class="cbp-ntf-who">{{row.raisedByName}}</td>
        <td class="text-center">
         <span class="cbp-stage" ng-class="'cbp-stage-' + row.stage">{{stageLabel(row.stage)}}</span>
        </td>
        <%-- Level 1 and Level 2 fill in as the draft moves, so one row shows the whole trail. --%>
        <td class="cbp-lvl">
         <span ng-if="row.level1Name">
          <span class="cbp-lvl-name">{{row.level1Name}}</span>
          <div class="cbp-lvl-dt">{{row.level1Dt}}</div>
         </span>
         <span class="cbp-lvl-wait" ng-if="!row.level1Name">Pending</span>
        </td>
        <td class="cbp-lvl">
         <span ng-if="row.level2Name">
          <span class="cbp-lvl-name">{{row.level2Name}}</span>
          <div class="cbp-lvl-dt">{{row.level2Dt}}</div>
         </span>
         <span class="cbp-lvl-wait" ng-if="!row.level2Name">Pending</span>
        </td>
        <td>
         {{row.message}}
         <div class="cbp-lvl-dt" ng-if="row.lastDt != row.createdDt">Updated {{row.lastDt}}</div>
        </td>
        <td class="text-center">
         <a ng-if="row.draftNo" ng-click="openNotification(row); $event.stopPropagation();">
          <i class="fa fa-external-link"></i> Open
         </a>
        </td>
       </tr>
       <tr ng-if="visibleRows().length == 0">
        <td colspan="9" class="cbp-ntf-empty">
         <span ng-if="!filtersActive()">No notifications.</span>
         <span ng-if="filtersActive()">No notifications match these filters.</span>
        </td>
       </tr>
      </tbody>
     </table>
    </div>
   </div>
  </div>
 </div>
</div>
