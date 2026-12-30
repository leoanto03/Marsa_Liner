<%--
  Cash Bank Payment - Petra Sync (full screen).

  Shared by Cash Payment and Bank Payment through thin wrappers; the module is taken from the
  ui-router state data (data.paymentType) by cashBankPaymentPetraSyncCtrl. Lists every voucher
  eligible for Petra - posted, Neptune (C0002), not reversed - with its sync status
  (Not Synced / Synced / Changed / Failed) and lets the user push them.
--%>
<style>
.cbp-petra-chips{padding:10px 12px 4px 12px;}
.cbp-petra-chips .label{display:inline-block;margin:0 6px 6px 0;cursor:pointer;font-size:12px;padding:6px 10px;}
.cbp-petra-toolbar{padding:6px 12px 10px 12px;}
.cbp-petra-toolbar > .btn{margin:0 6px 6px 0;}
.cbp-petra-toolbar .cbp-petra-search{display:inline-block;width:260px;vertical-align:top;margin:0 6px 6px 0;}
.cbp-petra-msg{white-space:normal;word-break:break-word;min-width:240px;}
.cbp-petra-nowrap{white-space:nowrap;}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list">
  <div class="panel-heading panel-heading-list">
   <div class="row m-n">
    <div class="col-md-8 font-bold" style="font-size:16px;">
     <i class="fa fa-refresh"></i> Petra Sync &ndash; {{moduleLabel}}
    </div>
    <div class="col-md-4 text-right">
     <button class="btn btn-sm btn-default" type="button" data-ng-click="backToList();">
      <i class="fa fa-arrow-left"></i> Back to {{moduleLabel}} List
     </button>
    </div>
   </div>
  </div>

  <div class="col-md-12" style="font-size:13px;padding:8px 15px;color:#777;">
   Posted Neptune (C0002) vouchers that are not reversed. Petra allocates its own voucher number
   (MN-series); the Marsa voucher number is kept in Petra's Ref No. A voucher edited after a
   successful sync shows <b>Changed</b> &ndash; sync it again to update Petra.
  </div>

  <div class="cbp-petra-chips">
   <span class="label" ng-class="petra.filter === '' ? 'label-primary' : 'label-default'"
    ng-click="petra.filter = ''">All {{petra.rows.length}}</span>
   <span class="label" ng-class="petra.filter === 'Not Synced' ? 'label-warning' : 'label-default'"
    ng-click="petra.filter = 'Not Synced'">Not Synced {{petraCount('Not Synced')}}</span>
   <span class="label" ng-class="petra.filter === 'Changed' ? 'label-info' : 'label-default'"
    ng-click="petra.filter = 'Changed'">Changed {{petraCount('Changed')}}</span>
   <span class="label" ng-class="petra.filter === 'Failed' ? 'label-danger' : 'label-default'"
    ng-click="petra.filter = 'Failed'">Failed {{petraCount('Failed')}}</span>
   <span class="label" ng-class="petra.filter === 'Synced' ? 'label-success' : 'label-default'"
    ng-click="petra.filter = 'Synced'">Synced {{petraCount('Synced')}}</span>
  </div>

  <div class="cbp-petra-toolbar">
   <input type="text" class="form-control input-sm cbp-petra-search" placeholder="Search voucher / account / narration / message"
    ng-model="petra.search">
   <button class="btn btn-primary" type="button" data-ng-click="petraSyncSelected();"
    ng-disabled="petra.busy || petraTickedNos().length === 0">
    <span ng-if="petra.busy">Syncing...</span>
    <span ng-if="!petra.busy">Sync Selected <span ng-if="petraTickedNos().length > 0">({{petraTickedNos().length}})</span></span>
   </button>
   <button class="btn btn-warning" type="button" data-ng-click="petraSyncPending();"
    ng-disabled="petra.busy || petra.loading || petraPendingNos().length === 0">
    Sync All Pending ({{petraPendingNos().length}})
   </button>
   <button class="btn btn-default" type="button" data-ng-click="petraSyncFilesSelected();"
    ng-disabled="petra.busy || petraTickedNos().length === 0"
    title="Send only the attachments Petra does not have yet, for vouchers already synced">
    <i class="fa fa-paperclip"></i> Send Files
   </button>
   <button class="btn btn-info" type="button" data-ng-click="petraLoad();" ng-disabled="petra.busy || petra.loading">
    <i class="fa fa-refresh"></i> Refresh
   </button>
  </div>

  <div class="table-responsive">
   <table class="table table-striped table-bordered table-hover dataTable no-footer" width="100%">
    <thead class="dataTables-Main-Head">
     <tr role="row">
      <th style="width:28px;"><input type="checkbox" ng-model="petra.allTicked" ng-change="petraToggleAll()"></th>
      <th>Voucher No</th>
      <th>Voucher Dt</th>
      <th>Type</th>
      <th>Account</th>
      <th>Narration</th>
      <th class="text-right">TC Amt</th>
      <th class="text-right">BC Amt</th>
      <th class="text-center">Files</th>
      <th>Petra Voucher</th>
      <th>Status</th>
      <th>Last Sync</th>
      <th>Last Sync By</th>
      <th>Message</th>
     </tr>
    </thead>
    <tbody class="dataTables-Main-Body">
     <tr ng-if="petra.loading"><td colspan="14" class="text-center">Loading...</td></tr>
     <tr ng-if="!petra.loading && petraVisibleRows().length === 0">
      <td colspan="14" class="text-center text-muted">No vouchers to show.</td>
     </tr>
     <tr ng-repeat="row in petraVisibleRows()" data-ng-class="$index % 2 == 0 ? 'even' : 'odd'">
      <td><input type="checkbox" ng-model="petra.ticked[row.voucherNo]" ng-disabled="petra.busy"></td>
      <td class="cbp-petra-nowrap">{{row.voucherNo}}</td>
      <td class="cbp-petra-nowrap">{{row.voucherDt}}</td>
      <td>{{row.paymentType}}</td>
      <td style="white-space:normal;word-break:break-word;">{{row.accountName}}</td>
      <td style="white-space:normal;word-break:break-word;min-width:220px;">{{row.narration}}</td>
      <td class="text-right">{{row.tcAmount | number:2}}</td>
      <td class="text-right">{{row.bcAmount | number:2}}</td>
      <td class="text-center">
       <span ng-if="!row.fileCount" class="text-muted">&ndash;</span>
       <span ng-if="row.fileCount" class="label cbp-petra-nowrap" ng-class="petraFilesClass(row)"
        title="Files sent to Petra / files on the Marsa voucher">{{row.fileSentCount}}/{{row.fileCount}}</span>
      </td>
      <td class="cbp-petra-nowrap">{{row.petraVoucherNo}}</td>
      <td>
       <span class="label cbp-petra-nowrap"
        ng-class="{'label-success': row.syncStatus === 'Synced',
                   'label-warning': row.syncStatus === 'Not Synced',
                   'label-info':    row.syncStatus === 'Changed',
                   'label-danger':  row.syncStatus === 'Failed'}">{{row.syncStatus}}</span>
      </td>
      <td class="cbp-petra-nowrap">{{row.lastSyncDt}}</td>
      <td>{{row.lastSyncBy}}</td>
      <td class="cbp-petra-msg" ng-class="{'text-danger': row.syncStatus === 'Failed'}">{{row.message}}
       <div ng-if="row.fileMessage" class="text-danger"><i class="fa fa-paperclip"></i> {{row.fileMessage}}</div>
      </td>
     </tr>
    </tbody>
   </table>
  </div>
 </div>
</div>
