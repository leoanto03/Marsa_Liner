<style>
.table {
	width: 110%;
	max-width: 110%;
	margin-bottom: 20px;
}

.table>tbody>tr>td, .table>tfoot>tr>td {
	padding: 0px 0px !important;
	font-size: 10px;
}

.table>thead>tr>th {
	padding: 0px 12px 0px 12px;
	font-size: 11px;
}

.input-sm, .form-group-sm .form-control {
	height: 30px;
	padding: 0px 0px;
	font-size: 14px;
	line-height: 1.5;
	border-radius: 3px;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="panel panel-default panel-default-list" ng-controller="chStmtTabCtrl">
	<div class="table-responsive " style="height: 500px;">
		<input type="text"
			class="form-control width_15 b-none bold m-n-auto text-center input-sm"
			ng-model="row.charterHireCode" name="Charter Hire Code" readonly />
		<table id="dt_basic"
			class="table table-striped table-bordered table-hover dataTable no-footer"
			width="100%" role="grid" aria-describedby="dt_basic_info">
			<thead class="dataTables-Main-Head">
			<thead>
				<tr>
					<th rowspan="2"
						class="sorting width_2 padding-both-side-5 text-center">CH
						No</th>
					<th class="sorting width_18 padding-both-side-5  text-center"
						colspan="2">Charter Period</th>
					<th class="sorting width_5 padding-both-side-5 text-center"
						rowspan="2">Amount (USD)</th>
					<th class="sorting width_10 padding-both-side-5 text-center"
						colspan="5">Additional Amount</th>
					<th class="sorting width_5 padding-both-side-5 text-center"
						rowspan="2">Gross Amount</th>
					<th class="sorting width_20 padding-both-side-10 text-center"
						colspan="4">Deducted</th>
					<th class="sorting width_5 padding-both-side-5 text-center"
						rowspan="2">Net Amount</th>
					<th class="sorting width_5 padding-both-side-5 text-center"
						rowspan="2">Remitted Amount($)</th>
					<th class="sorting width_5 padding-both-side-5 text-center"
						rowspan="2">Remitted Date</th>
					<th class="sorting width_5 padding-both-side-5 text-center"
						rowspan="2">Formulate/Non-Formulate</th>
					<th class="sorting width_5 padding-both-side-5 text-center"
						rowspan="2">Action</th>
				</tr>
				<tr>
					<th class="width_1">From</th>
					<th class="width_1">To</th>
					<th class="width_1">Comm<!-- unication --></th>
					<th class="width_1">Lash<!-- ing --></th>
					<th class="width_1">Victual<!-- ing --></th>
					<th class="width_1">Entertain<!-- ment --></th>
					<!--<th class="width_1">FO Amt</th>
			<th class="width_1">GO Amt</th> -->
					<th class="width_1">Other</th>
					<th class="width_1">Add Comm</th>
					<th class="width_1">Survey</th>
					<th class="width_1">Off hires/ Bunkers</th>
					<th class="width_1">Misc / Agency</th>
				</tr>
			</thead>
			<tbody class="dataTables-Main-Body" 
				ng-repeat="(trIndex,objCharterHire) in charterHireHDRDynamicBean.charterHirDynObj[$index].lCharterHireStmtBean">
				<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
					<!-- ng-controller="chStmtTabCtrl" -->

					<input type="hidden" id="charterHireCode{{trIndex}}"
						ng-model="objCharterHire.charterHireCode" name="charterHireCode"
						value="charterHireCode">
					<input type="hidden" id="charterHireStmtCode{{trIndex}}"
						ng-model="objCharterHire.charterHireStmtCode"
						name="charterHireStmtCode" value="charterHireStmtCode">
					<input type="hidden" id="charterHireStmtCode{{trIndex}}"
						ng-model="objCharterHire.split" name="split" value="split">
					<input type="hidden" id="charterHireStmtCode{{trIndex}}"
						ng-model="objCharterHire.othersUsed" name="othersUsed"
						value="othersUsed">
					<input type="hidden" id="charterHireStmtCode{{trIndex}}"
						ng-model="objCharterHire.srno" name="srno" value="srno">
					<input type="hidden" id="charterHireStmtCode{{trIndex}}"
						ng-model="objCharterHire.days" name="days" value="days">
					<input type="hidden" id="charterHireStmtCode{{trIndex}}"
						ng-model="objCharterHire.vesselApprovalId" name="vesselApprovalId"
						value="vesselApprovalId">
					<input type="hidden" id="charterHireStmtCode{{trIndex}}"
						ng-model="objCharterHire.vesselcode" name="vesselcode"
						value="vesselcode">
					<input type="hidden" id="charterHireStmtCode{{trIndex}}"
						ng-model="objCharterHire.vesselName" name="vesselName"
						value="vesselName">
					<input type="hidden" id="charterHireStmtCode{{trIndex}}"
						ng-model="objCharterHire.flag" name="flag" value="flag">
					<input type="hidden" id="charterHireStmtCode{{trIndex}}"
						ng-model="objCharterHire.chartererName" name="chartererName"
						value="chartererName">
					<input type="hidden" id="charterHireStmtCode{{trIndex}}"
						ng-model="objCharterHire.voucherNo" name="voucherNo"
						value="voucherNo">

					<td class="width_2 padding-both-side-2  input-sm">{{objCharterHire.srno}}</td>

					<td class="width_10 padding-both-side-5 inputGroupContainer">
					<ng-bs3-datepicker date-format="DD/MM/YYYY HH:mm" ng-model="objCharterHire.charter_From_Period" property="objCharterHire.charter_From_Period" id="fromDate{{trIndex}}" ng-change="getCharterForStmt(objCharterHire,trIndex)"/>	
<!-- 					<input -->
<!-- 						type="text" class="form-control input-sm" -->
<!-- 						name="charter_From_Period" id="charter_From_Period{{trIndex}}" -->
<!-- 						ng-model="objCharterHire.charter_From_Period" -->
<!-- 						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase"> -->
					</td>
					<td class="width_10 padding-both-side-5 inputGroupContainer">
					<ng-bs3-datepicker date-format="DD/MM/YYYY HH:mm" ng-model="objCharterHire.charter_To_Period" property="objCharterHire.charter_To_Period" id="fromDate{{trIndex}}" ng-change="getCharterForStmt(objCharterHire,trIndex)"/>	
<!-- 					<input -->
<!-- 						type="text" class="form-control input-sm" name="charter_To_Period" -->
<!-- 						id="charter_To_Period{{trIndex}}" -->
<!-- 						ng-model="objCharterHire.charter_To_Period" -->
<!-- 						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase"> -->
					</td>


					<td class="width_3 padding-both-side-5 inputGroupContainer"><input
						type="text" class="form-control input-sm" name="charter_Amount"
						id="charter_Amount{{trIndex}}"
						ng-model="objCharterHire.charter_Amount"
						ng-keyup="calcDeductionamt(objCharterHire)"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase"
						disabled="objCharterHire.formulateCheck=='F'">
					</td>
					<td class="width_3 padding-both-side-5 inputGroupContainer"><input
						type="text" class="form-control input-sm" name="communicationS"
						id="communicationS{{trIndex}}"
						ng-model="objCharterHire.communicationS"
						ng-keyup="calcDeductionamt(objCharterHire)"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase"
						disabled="objCharterHire.formulateCheck=='F'">
					</td>
					<!--  -->
					<td class="width_3 padding-both-side-5 inputGroupContainer"><input
						type="text" class="form-control input-sm" name="lashingS"
						id="lashingS{{trIndex}}" ng-model="objCharterHire.lashingS"
						ng-keyup="calcDeductionamt(objCharterHire)"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase"
						ng-disabled="objCharterHire.formulateCheck=='F'">
					</td>
					<td class="width_3 padding-both-side-5 inputGroupContainer"><input
						type="text" class="form-control input-sm" name="victualingS"
						id="victualingS{{trIndex}}" ng-model="objCharterHire.victualingS"
						ng-keyup="calcDeductionamt(objCharterHire)"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase"
						disabled="objCharterHire.formulateCheck=='F'">
					</td>
					<td class="width_3 padding-both-side-5 inputGroupContainer"><input
						type="text" class="form-control input-sm" name="entertainmentS"
						id="entertainmentS{{trIndex}}"
						ng-model="objCharterHire.entertainmentS"
						ng-keyup="calcDeductionamt(objCharterHire)"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase"
						disabled="objCharterHire.formulateCheck=='F'">
					</td>
					<!--  -->

					<!-- <td class="width_3 padding-both-side-5 inputGroupContainer">
       	<input  type="text" class="form-control input-sm" name="foAmt" id="other{{trIndex}}" ng-model="objCharterHire.foAmt" ng-keyup="calcDeductionamt(objCharterHire)" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" ng-disabled=" (objCharterHire.voucherNo) ?  true : flase">
       </td>
       
        <td class="width_3 padding-both-side-5 inputGroupContainer">
       	<input  type="text" class="form-control input-sm" name="goAmt" id="other{{trIndex}}" ng-model="objCharterHire.goAmt" ng-keyup="calcDeductionamt(objCharterHire)" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" ng-disabled=" (objCharterHire.voucherNo) ?  true : flase">
       </td>
        -->
					<td class="width_3 padding-both-side-5 inputGroupContainer"><input
						type="text" class="form-control input-sm" name="other"
						id="other{{trIndex}}" ng-model="objCharterHire.other"
						ng-keyup="calcDeductionamt(objCharterHire)"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase">
					</td>


					<td class="width_3 padding-both-side-5 inputGroupContainer"><input
						type="text" class="form-control input-sm" name="gross_amount"
						id="gross_amount{{trIndex}}"
						ng-model="objCharterHire.gross_amount"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase">
					</td>


					<td class="width_3 padding-both-side-5 inputGroupContainer"><input
						type="text" class="form-control input-sm" name="add_comm"
						id="add_comm{{trIndex}}" ng-model="objCharterHire.add_comm"
						ng-keyup="calcDeductionamt(objCharterHire)"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase">
					</td>
					<td class="width_3 padding-both-side-2 inputGroupContainer"><input
						type="text" class="form-control input-sm" name="survey"
						id="survey{{trIndex}}" ng-model="objCharterHire.survey"
						ng-keyup="calcDeductionamt(objCharterHire)"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase">
					</td>
					<td class="width_3 padding-both-side-2 inputGroupContainer"><input
						type="text" class="form-control input-sm" name="offhire_bunker"
						id="offhire_bunker{{trIndex}}"
						ng-model="objCharterHire.offhire_bunker"
						ng-keyup="calcDeductionamt(objCharterHire)"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase">
					</td>
					<td class="width_3 padding-both-side-2 inputGroupContainer"><input
						type="text" class="form-control input-sm" name="misc_agency"
						id="misc_agency{{trIndex}}" ng-model="objCharterHire.misc_agency"
						ng-keyup="calcDeductionamt(objCharterHire)"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase">
					</td>


					<td class="width_5 padding-both-side-2 inputGroupContainer"><input
						type="text" class="form-control input-sm" name="net_amount"
						id="net_amount{{trIndex}}" ng-model="objCharterHire.net_amount"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase">
					</td>
					<td class="width_5 padding-both-side-2 inputGroupContainer"><input
						type="text" class="form-control input-sm" name="remitted_amount"
						id="remitted_amount{{trIndex}}"
						ng-model="objCharterHire.remitted_amount"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase">
					</td>
					<td class="width_10 padding-both-side-2 inputGroupContainer">
						<input type="text" class="form-control input-sm"
						name="remitted_amount" id="remitted_date{{trIndex}}"
						ng-model="objCharterHire.remitted_date"
						ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
						ng-disabled=" (objCharterHire.voucherNo) ?  true : flase">
						<!--  <div class="input-group input-append date" id="chequeDate{{trIndex}}">
          <input type="text" class="form-control input-sm" name="remitted_date"  style=" width: 100px; " id="remitted_date{{trIndex}}" ng-model="objCharterHire.remitted_date"  ng-disabled=" (objCharterHire.voucherNo) ?  true : flase" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div> -->
					</td>
					<td class="width_10" ng-init = "objCharterHire.formulateCheck='F'">
						<input type="radio" class=""  
						name="formulate{{trIndex}}" id="form{{trIndex}}" value="F"
						ng-model="objCharterHire.formulateCheck" ng-disabled=" (objCharterHire.voucherNo?  true : false">Formulate
						<input type="radio" class="" 
						name="formulate{{trIndex}}" id="form{{trIndex}}" value="NF"
						ng-model="objCharterHire.formulateCheck" ng-disabled=" (objCharterHire.voucherNo) ?  true : false">Non-Formulate
						</td>
					<td class="width_10 padding-both-side-2 inputGroupContainer">
						<span style="display: inline-block; margin: 2px;"> <i
							class="fa  fa-pencil text-success text input-sm"
							data-ng-click="updateRow(objCharterHire)" title="Update"
							ng-hide="(objCharterHire.voucherNo) ?  true : flase"
							ng-if="(objCharterHire.charterHireStmtCode)!=''"></i>
					</span><span style="display: inline-block; margin: 2px;"> <i
							class="fa  fa-save text-success text input-sm"
							data-ng-click="saveStmtRow(objCharterHire,trIndex)" title="save"
							ng-hide="(objCharterHire.charterHireStmtCode)!=''"></i>
					</span> <span style="display: inline-block; margin: 2px;"> <i
							class="fa fa-download text-success text input-sm"
							ng-if="(objCharterHire.charterHireStmtCode)!=''"
							data-ng-click="exportData(objCharterHire)" title="Download Stmt"></i>
							<a id="tbExcelExport" style="display: none"
							href={{CharterHire.filePath}} download={{CharterHire.fileName}}></a>
					</span> <span style="display: inline-block; margin: 2px;"> <i
							class="icon-envelope text-success input-sm"
							ng-if="(objCharterHire.charterHireStmtCode)!=''"
							data-ng-click="sendMail(objCharterHire)" title="Send Mail"></i>
					</span> <span style="display: inline-block; margin: 2px;"> <i
							class="fa fa-check  input-sm  text-success"
							ng-if="(objCharterHire.charterHireStmtCode)!='' && (objCharterHire.remittanceDate)==''"
							ng-click="approveStmt(objCharterHire)" title="Approve"
							ng-hide="(objCharterHire.voucherNo) ?  true : flase"> </i>
					</span><span style="display: inline-block; margin: 2px;"> <i
							class="fa fa-trash  input-sm  text-danger"
							ng-click="deleteStmtRow(objCharterHire,trIndex)" title="Delete"
							ng-hide="(objCharterHire.charterHireStmtCode)!=''"> </i>
					</span>
					</td>
				</tr>
			</tbody>
		</table>
		<button ng-click="addHireStmtRow()" class="btn btn-primary" type="button" ng-if="vesselMasterBean.isFlag=='Chartered - MARSALINER'">
			<i class="fa fa-plus"></i> Add Row
		</button>
	</div>
	<footer class="panel-footer panel-footer-list">
		<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
		<div class="form-actions">
			<div class="row">
				<div class="col-md-12" id="draft">
					<button class="btn btn-danger"
						ng-click="redirectToState('app.operations.postfixture.list')"
						type="button">
						<i class="fa fa-close"></i> Cancel
					</button>
				</div>
			</div>
		</div>
	</footer>
</div>
>
