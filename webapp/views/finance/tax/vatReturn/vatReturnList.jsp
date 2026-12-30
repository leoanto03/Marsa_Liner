<style>
.brk{
width:120px;
     display:block;
    word-break:break-all;
}
.body {
    background-color: #00ff00;
}
</style>

<%@ taglib prefix="security"
 uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
    	<input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body vr">
   <form novalidate name="vatForm">

    <!-- ============ FILTERS ============ -->
    <div class="vr-card vr-filter">

     <div class="vr-field">
      <label>Type</label>
      <selectivity list="typeList" property="vatReturn.type" id="type"
       object="tempDropDownObj"></selectivity>
     </div>

     <div class="vr-field" ng-if="vatReturn.type == 1">
      <label>Month</label>
      <multiselectivity list="monthList" property="vatReturn.month" id="month"
       ng-model="vatReturn.month" object="tempDropDownObj"></multiselectivity>
     </div>

     <div class="vr-field" ng-if="vatReturn.type == 1">
      <label>Year</label>
      <selectivity list="yearList" property="vatReturn.year" id="year"
       object="tempDropDownObj"></selectivity>
     </div>

     <div class="vr-field" ng-if="vatReturn.type == 2">
      <label>From Date</label>
      <div class="input-group input-append date">
       <ng-bs3-datepicker data-ng-model="vatReturn.fromDate"
        id="fromDate" name="fromDate" form-name="vatForm"
        friendly-name="From Date" validation="required" />
      </div>
     </div>

     <div class="vr-field" ng-if="vatReturn.type == 2">
      <label>To Date</label>
      <div class="input-group input-append date">
       <ng-bs3-datepicker data-ng-model="vatReturn.toDate"
        id="toDate" name="toDate" form-name="vatForm"
        friendly-name="To Date" validation="required" />
      </div>
     </div>

     <div class="vr-actions">
      <button class="vr-btn vr-btn-primary" type="button" ng-click="view()"
       ng-disabled="loading">
       <i class="fa fa-search"></i> Search
      </button>

      <button class="vr-btn vr-btn-outline" type="button"
       ng-click="vatReturnExcel()">
       <i class="fa fa-file-excel-o"></i> Export Excel
      </button>

      <a id="vatExcel" href="" download=""></a>

      <button class="vr-btn vr-btn-ghost" type="reset" ng-click="reset()">
       <i class="fa fa-undo"></i> Reset
      </button>
     </div>
    </div>

    <div class="vr-loading" ng-show="loading">
     <i class="fa fa-spinner fa-spin"></i> Loading VAT return...
    </div>

    <div ng-show="showReport">

     <!-- ============ PERIOD + KPI CARDS ============ -->
     <div class="vr-period">
      <strong>VAT Return &mdash; {{periodLabel}}</strong>
     </div>

     <div class="vr-kpis">
      <div class="vr-card vr-kpi out">
       <div class="ico"><i class="fa fa-arrow-circle-up"></i></div>
       <div>
        <div class="lbl">Output VAT</div>
        <div class="val">{{(kpi.outputVat || 0) | number:2}}</div>
        <div class="sub">AED, VAT on sales</div>
       </div>
      </div>
      <div class="vr-card vr-kpi in">
       <div class="ico"><i class="fa fa-arrow-circle-down"></i></div>
       <div>
        <div class="lbl">Input VAT</div>
        <div class="val">{{(kpi.inputVat || 0) | number:2}}</div>
        <div class="sub">AED, recoverable on purchases</div>
       </div>
      </div>
      <div class="vr-card vr-kpi net" ng-class="netVatDue() >= 0 ? 'due' : 'refund'">
       <div class="ico"><i class="fa fa-exchange"></i></div>
       <div>
        <div class="lbl">{{netVatDue() >= 0 ? 'Net VAT payable' : 'Net VAT refundable'}}</div>
        <div class="val">{{netVatDue() | number:2}}</div>
        <div class="sub">AED, output less input</div>
       </div>
      </div>
      <div class="vr-card vr-kpi cn">
       <div class="ico"><i class="fa fa-undo"></i></div>
       <div>
        <div class="lbl">Credit notes included</div>
        <div class="val">{{creditNoteTotal}}</div>
        <div class="sub">listed in the tabs below</div>
       </div>
      </div>
     </div>

     <!-- ============ TABS ============ -->
     <div class="vr-card vr-tabs">
      <div class="vr-tabbar">
       <button type="button" class="vr-tab t1" ng-class="{active: ui.tab == 'summary'}" ng-click="ui.tab = 'summary'">Return Summary</button>
       <button type="button" class="vr-tab t2" ng-class="{active: ui.tab == 'sr'}" ng-click="ui.tab = 'sr'">Standard Rated <span class="vr-count">{{tabs.sr.rows.length}}</span></button>
       <button type="button" class="vr-tab t3" ng-class="{active: ui.tab == 'zr'}" ng-click="ui.tab = 'zr'">Zero Rated <span class="vr-count">{{tabs.zr.rows.length}}</span></button>
       <button type="button" class="vr-tab t4" ng-class="{active: ui.tab == 'os'}" ng-click="ui.tab = 'os'">Out of Scope <span class="vr-count">{{tabs.os.rows.length}}</span></button>
       <button type="button" class="vr-tab t5" ng-class="{active: ui.tab == 'in'}" ng-click="ui.tab = 'in'">Input VAT <span class="vr-count">{{tabs['in'].rows.length}}</span></button>
      </div>

      <!-- ---- Return Summary ---- -->
      <div class="vr-pane" ng-show="ui.tab == 'summary'">
       <div class="vr-pane-head">
        <h4>VAT Return Summary</h4>
        <span class="note">{{periodLabel}}. Figures in AED. Click an amount to see the transactions behind it.</span>
       </div>

       <div class="vr-sum-grid">
        <div class="vr-sum" ng-repeat="blk in summaryBlocks">
         <div class="vr-sum-title">{{blk.title}} <small>{{blk.tag}}</small></div>
         <table>
          <thead>
           <tr>
            <th></th>
            <th class="l"></th>
            <th>Amount (AED)</th>
            <th>{{blk.vatHead}}</th>
            <th>Adjustment (AED)</th>
           </tr>
          </thead>
          <tbody>
           <tr ng-repeat="row in blk.rows" ng-class="{total: row.kind == 'total', net: row.kind == 'net'}">
            <td class="no">{{row.no}}</td>
            <td>{{row.label}}</td>
            <td class="n" ng-class="amtClass(row.amt)">
             <a href="" ng-if="row.link && row.amt" ng-click="openLink(row.link)">{{row.amt | number:2}}</a>
             <span ng-if="!(row.link && row.amt) && row.amt !== null">{{row.amt | number:2}}</span>
            </td>
            <td class="n" ng-class="amtClass(row.vat)">
             <span ng-if="row.vat !== null">{{row.vat | number:2}}</span>
            </td>
            <td class="n"></td>
           </tr>
          </tbody>
         </table>
        </div>

        <div class="vr-net" ng-class="netVatDue() >= 0 ? 'due' : 'refund'">
         <div>
          <div class="lbl">{{netVatDue() >= 0 ? 'Net VAT payable for the period' : 'Net VAT refundable for the period'}}</div>
          <div class="lbl" style="opacity: .75;">Output {{(kpi.outputVat || 0) | number:2}} less Input {{(kpi.inputVat || 0) | number:2}}</div>
         </div>
         <div class="val">AED {{netVatDue() | number:2}}</div>
        </div>
       </div>
      </div>

      <!-- ---- Transaction tabs (Standard Rated / Zero Rated / Out of Scope / Input VAT) ---- -->
      <div class="vr-pane" ng-show="ui.tab != 'summary'">
       <div class="vr-pane-head">
        <h4>{{tabs[ui.tab].title}}</h4>
        <span class="note">{{tabs[ui.tab].note}} Credit notes are marked <span class="vr-chip">CN</span>.</span>
       </div>

       <div class="vr-chips" ng-show="ui.tab == 'sr'">
        <button type="button" class="vr-filter-chip" ng-class="{active: !ui.emirate}" ng-click="setEmirate('')">All <span class="vr-count">{{tabs.sr.rows.length}}</span></button>
        <button type="button" class="vr-filter-chip" ng-repeat="e in emirateChips" ng-class="{active: ui.emirate == e.label}" ng-show="e.count > 0" ng-click="setEmirate(e.label)">{{e.label}} <span class="vr-count">{{e.count}}</span></button>
       </div>

       <div class="vr-scroll">
        <table class="vr-table">
         <thead>
          <tr>
           <th>S No</th>
           <th class="left">Transaction No</th>
           <th>Date</th>
           <th class="left" ng-if="tabs[ui.tab].showEmirate">Emirate</th>
           <th class="left">{{tabs[ui.tab].party}}</th>
           <th class="left">VAT Reg. No</th>
           <th class="left" ng-if="tabs[ui.tab].showInvNo">Supplier Invoice No</th>
           <th class="left">Narration</th>
           <th class="left">Voyage</th>
           <th class="left">Port</th>
           <th>Amount</th>
           <th>VAT Amount</th>
           <th ng-if="tabs[ui.tab].showInvNo">Total Amount</th>
          </tr>
         </thead>
         <tbody>
          <tr ng-repeat="r in tabs[ui.tab].shown track by $index" ng-class="{'vr-cn': isCreditNote(r.transactionNo)}">
           <td class="ctr">{{$index + 1}}</td>
           <td><a href="" ng-click="printVatVoucher(r.transactionNo)">{{r.transactionNo}}</a><span class="vr-chip" ng-if="isCreditNote(r.transactionNo)">CN</span></td>
           <td class="ctr">{{r.transactionDt}}</td>
           <td ng-if="tabs[ui.tab].showEmirate">{{r.emirate}}</td>
           <td class="txt" title="{{r.customer}}">{{r.customer}}</td>
           <td>{{r.vatNo}}</td>
           <td ng-if="tabs[ui.tab].showInvNo">{{r.partyInvNo}}</td>
           <td class="txt" title="{{r.narration}}">{{r.narration}}</td>
           <td>{{r.voyage}}</td>
           <td>{{r.port}}</td>
           <td class="num" ng-class="amtClass(r.amount)">{{(r.amount || 0) | number:2}}</td>
           <td class="num" ng-class="amtClass(r.tax)">{{(r.tax || 0) | number:2}}</td>
           <td class="num" ng-if="tabs[ui.tab].showInvNo" ng-class="amtClass(r.amount + r.tax)"><strong>{{((r.amount || 0) + (r.tax || 0)) | number:2}}</strong></td>
          </tr>
          <tr ng-if="!tabs[ui.tab].shown.length">
           <td colspan="13" class="vr-empty"><i class="fa fa-file-text-o"></i>{{tabs[ui.tab].empty}}</td>
          </tr>
         </tbody>
         <tfoot>
          <tr>
           <td ng-attr-colspan="{{(tabs[ui.tab].showEmirate || tabs[ui.tab].showInvNo) ? 9 : 8}}">Total ({{tabs[ui.tab].shown.length}})</td>
           <td class="num">{{tabs[ui.tab].totals.amount | number:2}}</td>
           <td class="num">{{tabs[ui.tab].totals.tax | number:2}}</td>
           <td class="num" ng-if="tabs[ui.tab].showInvNo">{{tabs[ui.tab].totals.total | number:2}}</td>
          </tr>
         </tfoot>
        </table>
       </div>
      </div>
     </div>
    </div>

<!--     <div ng-if = "viewSummary1"> <div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection"> -->
<!--    <div class="table-responsive "> -->
<!--     <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info"> -->
<!--      <thead class="dataTables-Main-Head"> -->
<!--       <tr role="row"> -->
<!-- 							 <th class=" width_5">Week</th> -->
<!-- 							 <th class=" width_5 text-center">Number Of CN</th> -->
<!-- 								<th class=" width_5 text-center">Sum Of CN</th> -->
<!-- 								<th class=" width_5 text-center">Sum Of Rebilled</th> -->
<!-- 								<th class=" width_5 text-center">Sum Of GainorLoss</th> -->
<!-- 								<th class=" width_5 text-center">Sum Of CN Amount for THC Billing Error</th> -->
<!-- 								<th class=" width_5 text-center">Sum Of CN Amount for DF/Swap Billing Error (USD)</th> -->
<!-- 						</tr> -->
          
<!--        </thead> -->
      
<!--        <tbody class="tr-tbody"  data-ng-class="$index % 2 == 0? 'even' : 'odd'" -->
<!-- 								ng-repeat="(trIndex, objTranslationItem) in displayedCollection"> -->
<!--         <tr ng-show="objTranslationItem.week=='Total'"> -->
<!-- 								<td class = "body">  {{objTranslationItem.week}}</td> -->
<!-- 								<td class = "text-right body">  {{objTranslationItem.numOfCN}}</td> -->
<!-- 								<td class="text-right body">{{objTranslationItem.sumOfCN}}</td> -->
<!-- 								<td class="text-right body">{{objTranslationItem.sumOfRebill}}</td> -->
<!-- 								<td class="text-right body">{{objTranslationItem.sumOfGRL}}</td> -->
<!-- 								<td class="text-right body">{{objTranslationItem.thc}}</td> -->
<!-- 								<td class="text-right body">{{objTranslationItem.df}}</td></tr> -->
								
<!-- 								  <tr ng-hide="objTranslationItem.week=='Total'"> -->
<!-- 								<td >{{objTranslationItem.week}}</td> -->
<!-- 								<td class = "text-right">  {{objTranslationItem.numOfCN}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.sumOfCN}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.sumOfRebill}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.sumOfGRL}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.thc}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.df}}</td></tr> -->
							
							
<!--             </tbody>  -->
<!--      </table> -->
   
<!--     </div> -->
<!--    <footer class="panel-footer"> -->
<%--     	<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%> --%>
<!--    </footer> -->
<!--   </div> -->
<!--   </div> -->

  
<!--   <div ng-if = "viewDetails1" class="panel panel-default panel-default-list" -->
<!-- 		st-table="displayedCollection" st-safe-src="rowCollection"> -->
<%-- 		<%-- <div --%>
<%-- 			class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold"> --%>
<%-- 			 <%@include file="/views/layout/panel-header-no-breadcrumb.jsp"%> --%>
<%-- 		</div> --%> 
<!-- 		<div class="panel-body float-left padding-0" style="width:100%;"> -->
<!-- 			<div class="table-responsive "> -->
<!-- 				<table class="table table-striped table-hover dataTable no-footer"> -->
<!-- 					<thead class="dataTables-Main-Head"> -->
<!-- 							<tr role="row"> -->
<!-- 								<th class=" width_9">Year</th> -->
<!-- 								<th class=" width_12">Week</th> -->
<!-- 								<th class=" width_9">Creditnote No</th> -->
<!-- 								<th class=" width_9">Invoice No</th> -->
<!-- 								<th class=" width_9">Company Name</th> -->
<!-- 								<th class=" width_12">Invoice Date</th> -->
<!-- 								<th class=" width_9">Vessel</th> -->
<!-- 								<th class=" width_9">Voyage</th> -->
<!-- 								<th class=" width_9">POL</th> -->
<!-- 								<th class=" width_9">POD</th> -->
<!-- 								<th class=" width_9">Creditnote Amt</th> -->
<!-- 								<th class=" width_9">Rebill invoice No</th> -->
<!-- 								<th class=" width_9">Rebilled Amount</th> -->
<!-- 								<th class=" width_9">Gain/Loss</th> -->
<!-- 								<th class=" width_9">Reason For Creditnote</th> -->
<!-- 								<th class=" width_9">CN Amount for THC Billing Error</th> -->
<!-- 								<th class=" width_9">CN Amount for DF/Swap Billing Error (USD)</th> -->
<!-- 								<th class=" width_9">Person Applied For CN</th> -->
<!-- 								<th class=" width_9">Status</th> -->
								
<!-- 							</tr> -->
<!-- 						</thead> -->
<!-- 					<tbody class="dataTables-Main-Body"> -->
<!-- 							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" -->
<!-- 								ng-repeat="(trIndex, objTranslationItem) in displayedCollection"> -->
								
<!-- 								<td class = "brk">{{objTranslationItem.week}}</td> -->
<!-- 								<td >{{objTranslationItem.creditnoteNo}}</td> -->
<!-- 								<td >{{objTranslationItem.invoiceNo}}</td> -->
<!-- 								<td >{{objTranslationItem.cmpyName}}</td> -->
<!-- 								<td class = "brk">{{objTranslationItem.invoiceDt}}</td> -->
<!-- 								<td >{{objTranslationItem.vessel}}</td> -->
<!-- 								<td class = "brk">{{objTranslationItem.voyage}}</td> -->
<!-- 								<td >{{objTranslationItem.pol}}</td> -->
<!-- 								<td >{{objTranslationItem.pod}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.creditnoteAmt}}</td> -->
<!-- 								<td >{{objTranslationItem.rebilledInv}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.rebilledAmt}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.gainorloss}}</td> -->
<!-- 								<td class = "brk">{{objTranslationItem.narration}}</td>		 -->
<!-- 								<td >{{objTranslationItem.thc}}</td> -->
<!-- 								<td >{{objTranslationItem.df}}</td> -->
<!-- 								<td >{{objTranslationItem.createdBy}}</td> -->
<!-- 								<td >{{objTranslationItem.status}}</td>				 -->
<!-- 							</tr> -->
<!-- 						</tbody> -->
<!-- 				</table> -->
<!-- 			</div> -->
<!-- 			<footer class="panel-footer panel-footer-list"> -->
<%-- 				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%> --%>
<!-- 			</footer> -->
<!-- 		</div> -->
<!-- 	</div> -->
	
			
  
  </form>
  </div>
</div>
</div>
