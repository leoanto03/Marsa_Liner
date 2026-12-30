<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.bsr-table td, .bsr-table th { font-size: 12px; vertical-align: top !important; }
.bsr-amt { text-align: right; white-space: nowrap; }
.bsr-date { white-space: nowrap; }
.bsr-side { background: #e8eef5; text-align: center; font-weight: bold; }
.bsr-split { border-left: 3px solid #7a8ba0 !important; }
.bsr-done td { color: #8a8a8a; background: #f3f3f3; }
.bsr-done td.bsr-action { background: #fff; }
.bsr-table tr.bsr-pair td { background: #e3f4dc; }
.bsr-table tr.bsr-hover td { background: #ffe9a8; }
.bsr-no { display: inline-block; min-width: 22px; margin-left: 4px; padding: 0 5px; border-radius: 10px; background: #3c763d; color: #fff; font-weight: bold; text-align: center; }
.bsr-warn td {background: #fcf8e3; color: #8a6d3b; }
.bsr-heading { padding: 8px 12px; margin: 0; font-size: 14px; font-weight: bold; border: 1px solid #ddd; }
.bsr-mismatch { background: #f2dede; color: #a94442; border-color: #ebccd1; }
.bsr-clear { background: #dff0d8; color: #3c763d; border-color: #d6e9c6; }
.bsr-tabs { margin-bottom: 15px; }
.bsr-tabs li a { font-weight: bold; cursor: pointer; }
.bsr-tabs li:not(.active) a { color: #555 !important; background: #eee; }
.bsr-buttons { margin: 5px 0 10px; }
.bsr-buttons .btn { margin: 0 3px; }
.bsr-scroll { max-height: 420px; overflow: auto; margin-bottom: 15px; }
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal">
    <div class="row">
     <div class="col-md-12">
     <div class="col-md-3">
      <div class="form-group">
       <label class="control-label col-md-4">From Date<span style="color: red;">*</span></label>
       <div class="col-md-8">
        <div class="input-group date" id="bsr_from">
         <input type="text" class="form-control input-sm" id="bsrFromDate" placeholder="dd/mm/yyyy" />
         <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span></span>
        </div>
       </div>
      </div>
     </div>
     <div class="col-md-3">
      <div class="form-group">
       <label class="control-label col-md-4">To Date<span style="color: red;">*</span></label>
       <div class="col-md-8">
        <div class="input-group date" id="bsr_to">
         <input type="text" class="form-control input-sm" id="bsrToDate" placeholder="dd/mm/yyyy" />
         <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span></span>
        </div>
       </div>
      </div>
     </div>
     <div class="col-md-3">
      <div class="form-group">
       <label class="control-label col-md-4">Currency</label>
       <div class="col-md-8">
        <label class="radio-inline" ng-repeat="c in currencies"><input type="radio" name="bsrCurrency" ng-value="c" ng-model="$parent.filter.currency" ng-change="currencyChanged()" /> {{c}}</label>
       </div>
      </div>
     </div>
     <div class="col-md-3">
      <div class="form-group">
       <label class="control-label col-md-4">Bank<span style="color: red;">*</span></label>
       <div class="col-md-8">
        <select class="form-control input-sm" id="bsrBank" ng-model="filter.bankAcct" ng-options="b.id as b.text for b in banks | filter:ofCurrency">
         <option value="">Select Bank</option>
        </select>
       </div>
      </div>
     </div>
     <security:authorize access="hasRole('${form_code}_${upload}')">
     <div class="col-md-3">
      <div class="form-group">
       <label class="control-label col-md-4">File Type</label>
       <div class="col-md-8">
        <label class="radio-inline"><input type="radio" name="bsrFileType" value="EXCEL" ng-model="filter.fileType" /> Excel</label>
        <label class="radio-inline"><input type="radio" name="bsrFileType" value="PDF" ng-model="filter.fileType" /> PDF</label>
       </div>
      </div>
     </div>
     </security:authorize>
     </div>
    </div>
   </form>
   <div class="text-center bsr-buttons">
    <security:authorize access="hasRole('${form_code}_${view}')">
     <button class="btn btn-info" type="button" ng-click="load()" ng-disabled="busy">Load</button>
    </security:authorize>
    <security:authorize access="hasRole('${form_code}_${upload}')">
     <button class="btn btn-primary" type="button" ng-click="chooseFile()" ng-disabled="busy">Upload Bank Statement</button>
     <input type="file" id="bsrFile" style="display: none;" />
    </security:authorize>
    <security:authorize access="hasRole('${form_code}_${add}')">
     <button class="btn btn-success" type="button" ng-click="reconcile()" ng-disabled="busy">Reconcile</button>
    </security:authorize>
    <security:authorize access="hasRole('${form_code}_${view}')">
     <button class="btn btn-warning" type="button" ng-click="viewReconciled()" ng-disabled="busy">View Reconciled</button>
    </security:authorize>
    <button class="btn btn-default" type="button" ng-click="reset()" ng-disabled="busy">Reset</button>
    <span ng-if="busy" class="text-muted">Please wait...</span>
   </div>
  </div>

  <div class="panel-body" ng-if="data">
   <div class="alert alert-warning" ng-repeat="gap in data.gaps">
    Statement lines seem to be missing between {{gap}}. Upload the statement for that period.
   </div>
   <div class="alert alert-info" ng-if="shown.bankAcct && !data.lineCount">
    No bank statement lines are uploaded for this bank and period. The book entries are listed below.
   </div>

   <div class="alert alert-info" ng-if="!shown.bankAcct">Showing the book entries of all {{shown.currency}} banks. Select a bank to upload its statement and reconcile.</div>

   <ul class="nav nav-tabs bsr-tabs" ng-if="data.split || data.matches.length || view.tab == 'done'">
    <li ng-class="{active : view.tab == 'open'}">
     <a href="" ng-click="view.tab = 'open'">Unreconciled (<span ng-if="data.split">bank {{data.bankOnly.length}} / book </span>{{data.bookOnly.length}})</a>
    </li>
    <li ng-class="{active : view.tab == 'done'}">
     <a href="" ng-click="view.tab = 'done'">Reconciled ({{data.matches.length}})</a>
    </li>
   </ul>

   <!-- reconciled, read only -->
   <div ng-if="view.tab == 'done'">
    <div class="alert alert-info" ng-if="!data.matches.length">Nothing is reconciled for these dates yet.</div>
    <div class="alert alert-success" ng-if="data.matches.length">
     <b>{{data.matches.length}} reconciled match(es)</b> from {{data.done.from | bsrDate}} to {{data.done.to | bsrDate}}
     &nbsp;|&nbsp; Money in {{data.done.moneyIn | number:2}} &nbsp;|&nbsp; Money out {{data.done.moneyOut | number:2}}
    </div>
    <div class="bsr-scroll" ng-if="data.matches.length">
     <table class="table table-bordered table-condensed bsr-table">
      <thead>
       <tr><th colspan="4" class="bsr-side">Bank Statement</th><th colspan="5" class="bsr-side bsr-split">Our Book</th><th></th></tr>
       <tr>
        <th>Date</th><th>Narration</th><th class="bsr-amt">Debit</th><th class="bsr-amt">Credit</th>
        <th class="bsr-split">Transaction No</th><th>Date</th><th>Paid To / Received From</th><th class="bsr-amt">Debit</th><th class="bsr-amt">Credit</th>
        <th></th>
       </tr>
      </thead>
      <tbody ng-repeat="m in data.matches">
       <tr ng-if="m.warning" class="bsr-warn"><td colspan="10"><span class="glyphicon glyphicon-warning-sign"></span> {{m.warning}}</td></tr>
       <tr class="bsr-done" ng-repeat="row in m.rows">
        <td class="bsr-date">{{row.line.txnDate | bsrDate}}</td>
        <td>{{row.line.narration}}<div class="text-info" ng-if="!shown.bankAcct && row.line.bankAcct">{{bankName(row.line.bankAcct)}}</div></td>
        <td class="bsr-amt">{{row.line.debit | bsrAmount}}</td>
        <td class="bsr-amt">{{row.line.credit | bsrAmount}}</td>
        <td class="bsr-split">{{row.entry.voucherNo}}</td>
        <td class="bsr-date">{{row.entry.voucherDate | bsrDate}}</td>
        <td title="{{row.entry.narration}}">{{row.entry.party}}<div class="text-info" ng-if="!shown.bankAcct && row.entry.bankAcct">{{bankName(row.entry.bankAcct)}}</div></td>
        <td class="bsr-amt">{{row.entry.voucherType == 'CBR' ? (row.entry.amount | bsrAmount) : ''}}</td>
        <td class="bsr-amt">{{row.entry.voucherType == 'CBP' ? (row.entry.amount | bsrAmount) : ''}}</td>
        <td class="bsr-action" ng-if="$first" rowspan="{{m.rows.length}}">
         <span class="label label-default" title="{{m.matchedBy}} {{m.matchedDate}}">{{m.matchType == 'AUTO' ? 'Auto' : 'Manual'}}</span>
         <security:authorize access="hasRole('${form_code}_${delete}')">
          <button type="button" class="btn btn-xs btn-link" ng-click="undo(m)" ng-disabled="busy">Undo</button>
         </security:authorize>
        </td>
       </tr>
      </tbody>
     </table>
    </div>
   </div>

   <!-- unreconciled -->
   <div ng-show="view.tab == 'open'">
   <div class="alert alert-success" ng-if="data.pairCount">
    <b>{{data.pairCount}} match(es) found.</b> They are ticked, in green, with the same number on both sides, and will be matched when you click Reconcile. Untick a pair to leave it out.
    Point at a row to see its partner. Nothing is saved yet.
   </div>
   <div class="row">
    <div class="col-md-6" ng-if="data.split">
     <h4 class="bsr-heading" ng-class="data.bankOnly.length ? 'bsr-mismatch' : 'bsr-clear'">
      Bank Statement - {{data.bankOnly.length ? 'not reconciled (' + data.bankOnly.length + ')' : 'no mismatch'}}
      <span class="pull-right" ng-if="data.bankOnly.length">Dr {{totals.bankDebit | number:2}} | Cr {{totals.bankCredit | number:2}}</span>
     </h4>
     <div class="bsr-scroll">
      <table class="table table-bordered table-hover table-condensed bsr-table">
       <thead><tr><th><input type="checkbox" ng-if="shown.bankAcct && data.foundCount" ng-checked="data.pairCount > 0" ng-click="tickAll()" title="Untick / tick all matches" /></th><th>Date</th><th>Narration</th><th class="bsr-amt">Debit</th><th class="bsr-amt">Credit</th></tr></thead>
       <tbody>
        <tr ng-repeat="line in data.bankOnly" ng-class="{'bsr-pair' : line.pairNo, 'bsr-hover' : line.pairNo &amp;&amp; hover.no === line.pairNo}"
          ng-mouseenter="hover.no = line.pairNo" ng-mouseleave="hover.no = null">
         <td class="bsr-date"><input type="checkbox" ng-if="shown.bankAcct" ng-model="line.selected" ng-change="tick(line)" /><span class="bsr-no" ng-if="line.pairNo">{{line.pairNo}}</span></td>
         <td class="bsr-date">{{line.txnDate | bsrDate}}</td>
         <td>{{line.narration}}<div class="text-info" ng-if="!shown.bankAcct">{{bankName(line.bankAcct)}}</div></td>
         <td class="bsr-amt">{{line.debit | bsrAmount}}</td>
         <td class="bsr-amt">{{line.credit | bsrAmount}}</td>
        </tr>
       </tbody>
      </table>
     </div>
    </div>
    <div ng-class="data.split ? 'col-md-6' : 'col-md-12'">
     <h4 class="bsr-heading" ng-class="!data.split ? 'bsr-side' : data.bookOnly.length ? 'bsr-mismatch' : 'bsr-clear'">
      Our Book - {{!data.split ? 'entries (' + data.bookOnly.length + ')' : data.bookOnly.length ? 'not reconciled (' + data.bookOnly.length + ')' : 'no mismatch'}}
      <span class="pull-right" ng-if="data.bookOnly.length">Dr {{totals.bookDebit | number:2}} | Cr {{totals.bookCredit | number:2}}</span>
     </h4>
     <div class="bsr-scroll">
      <table class="table table-bordered table-hover table-condensed bsr-table">
       <thead><tr><th ng-if="data.split"><input type="checkbox" ng-if="data.foundCount" ng-checked="data.pairCount > 0" ng-click="tickAll()" title="Untick / tick all matches" /></th><th>Transaction No</th><th>Date</th><th>Paid To / Received From, Narration</th><th class="bsr-amt">Debit</th><th class="bsr-amt">Credit</th></tr></thead>
       <tbody>
        <tr ng-repeat="entry in data.bookOnly" ng-class="{'bsr-pair' : entry.pairNo, 'bsr-hover' : entry.pairNo &amp;&amp; hover.no === entry.pairNo}"
          ng-mouseenter="hover.no = entry.pairNo" ng-mouseleave="hover.no = null">
         <td class="bsr-date" ng-if="data.split"><input type="checkbox" ng-model="entry.selected" ng-change="tick(entry)" /><span class="bsr-no" ng-if="entry.pairNo">{{entry.pairNo}}</span></td>
         <td class="bsr-date">{{entry.voucherNo}}</td>
         <td class="bsr-date">{{entry.voucherDate | bsrDate}}</td>
         <td><b>{{entry.party}}</b><br />{{entry.narration}}<div class="text-info" ng-if="!shown.bankAcct">{{bankName(entry.bankAcct)}}</div></td>
         <td class="bsr-amt">{{entry.voucherType == 'CBR' ? (entry.amount | bsrAmount) : ''}}</td>
         <td class="bsr-amt">{{entry.voucherType == 'CBP' ? (entry.amount | bsrAmount) : ''}}</td>
        </tr>
       </tbody>
      </table>
     </div>
    </div>
   </div>

   <security:authorize access="hasRole('${form_code}_${add}')">
    <div class="well well-sm" ng-if="selected.lines.length || selected.entries.length">
     Selected: bank {{selected.lines.length}} line(s) <b>{{selected.bankTotal | number:2}}</b>,
     book {{selected.entries.length}} entry(ies) <b>{{selected.bookTotal | number:2}}</b>
     <button type="button" class="btn btn-sm btn-warning" ng-click="matchSelected()"
       ng-disabled="busy || !selected.lines.length || !selected.entries.length || selected.bankTotal != selected.bookTotal">Match Selected</button>
     <span class="text-muted">The two totals must be equal.</span>
    </div>
   </security:authorize>

   <!-- rows with no partner -->
   <div ng-if="data.split">
    <div class="alert alert-success" ng-if="!mismatch.bankCount && !mismatch.bookCount"><b>No mismatch.</b> Every row has a partner.</div>
    <div class="alert alert-danger" ng-if="mismatch.bankCount || mismatch.bookCount">
     <h4 style="margin-top: 0;"><span class="glyphicon glyphicon-warning-sign"></span> Mismatch</h4>
     <div class="row">
      <div class="col-md-6">
       <b>Bank Statement: {{mismatch.bankCount}} line(s) not in our book</b>
       <div ng-if="mismatch.bankCount">Money in {{mismatch.bankIn | number:2}} &nbsp;|&nbsp; Money out {{mismatch.bankOut | number:2}}</div>
      </div>
      <div class="col-md-6">
       <b>Our Book: {{mismatch.bookCount}} entry(ies) not in the bank statement</b>
       <div ng-if="mismatch.bookCount">Money in {{mismatch.bookIn | number:2}} &nbsp;|&nbsp; Money out {{mismatch.bookOut | number:2}}</div>
       <div ng-if="mismatch.afterStatement">{{mismatch.afterStatement}} of these are dated after your statement ends ({{mismatch.lastDate | bsrDate}}). Upload the later statement to check them.</div>
      </div>
     </div>
    </div>
   </div>

   </div>

<%-- Uploaded files: hidden for the first version, remove this comment to bring it back.
   <!-- uploaded files -->
   <div ng-if="data.uploads.length">
    <h4 class="bsr-heading">Uploaded files</h4>
    <div class="bsr-scroll">
     <table class="table table-bordered table-condensed bsr-table">
      <thead><tr><th>File</th><th>Period</th><th class="bsr-amt">Lines added</th><th class="bsr-amt">Reconciled</th><th>Uploaded</th><th></th></tr></thead>
      <tbody>
       <tr ng-repeat="u in data.uploads">
        <td>{{u.file_name}}</td>
        <td class="bsr-date">{{u.from_date}} - {{u.to_date}}</td>
        <td class="bsr-amt">{{u.lines_added}}</td>
        <td class="bsr-amt">{{u.lines_matched}}</td>
        <td>{{u.uploaded_by}} {{u.uploaded_date}}</td>
        <td>
         <security:authorize access="hasRole('${form_code}_${delete}')">
          <button type="button" class="btn btn-xs btn-link" ng-click="deleteUpload(u)" ng-disabled="busy || u.lines_matched > 0">Remove</button>
         </security:authorize>
        </td>
       </tr>
      </tbody>
     </table>
    </div>
   </div>
--%>
  </div>
 </div>
</div>
