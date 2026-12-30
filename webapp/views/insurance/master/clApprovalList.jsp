<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="clApprovalForm" method="post" class="form-horizontal"
				novalidate>
				<div>
					<div class="row book-widget-row">
						<div class="col-md-12 padding-top-20 padding-bottom-20">
							<div class="col-md-4 "></div>
							<div class="col-md-4 ">
								<div class="form-group">

									<div class="col-md-3">
										<select class="form-control input-sm"
											data-ng-model="clApproval.year"
											ng-options="y for y in yearsListDrop"></select>
									</div>
									<div class="col-md-7">
										<select class="form-control input-sm"
											data-ng-model="clApproval.vessel"
											ng-options="y.id as y.text for y in clVesselList"></select>
									</div>
									<div class="col-md-2">
										<button class="btn btn-success btn-sm" ng-click="getClList()"
											type="button">
											<i class="fa fa-save"></i> Submit
										</button>
									</div>

								</div>
							</div>
							<div class="col-md-4 "></div>
						</div>
					</div>




					<div class="table-responsive " style="border: 0px solid red"
						st-table="displayedCollection" st-safe-src="rowCollection">
						<table
							class="table table-striped b-t b-light table-hover dataTable no-footer"
							style="border: 0px solid Red">
							<thead class="dataTables-Main-Head">
								<tr>
									<!-- 								<th class="width_20 text-center" rowspan="2">Insurance type ID</th> -->
									<th class="width_20 text-center" rowspan="2">Club</th>
									<th class="width_20 text-center" rowspan="2">Vessel Name</th>
									<th class="width_20 text-center" rowspan="2">GRT</th>
									<th class="width_10 text-center" rowspan="2">No of Days</th>
									<th class="width_10 text-center" rowspan="2">Value for
										FD&D</th>
									<th class="width_10 text-center" rowspan="2">Value for
										Bunker</th>
									<th class="width_10 text-center" rowspan="2">Rate for P&I</th>
									<th class="width_10 text-center" rowspan="2">Rate for
										DTH/H&M</th>
									<th class="width_10 text-center" rowspan="2">Rate for
										Bunker</th>
									<th class="width_10 text-center" rowspan="2">Premium for
										P&I</th>
									<th class="width_10 text-center" rowspan="2">Premium for
										DTH/H&M</th>
									<th class="width_10 text-center" rowspan="2">Premium for
										FD&D</th>
									<th class="width_10 text-center" rowspan="2">Premium for
										Bunker</th>
									<th class="width_10 text-center" rowspan="2">Sum</th>
									<th class="width_10 text-center" rowspan="2">Premium</th>
									<!-- <th class="width_40 text-center" colspan="4">Due Period</th> -->

								</tr>
								<!-- <tr>
									<th class="width_16 text-center">Quarter-1</th>
									<th class="width_16 text-center">Quarter-2</th>
									<th class="width_16 text-center">Quarter-3</th>
									<th class="width_16 text-center">Quarter-4</th>
								</tr> -->
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-repeat="objItem in displayedCollection">
									<!-- 									<td class="text-center" data-ng-bind="objItem.insuranceTypeId">Insurance type ID</td> -->
									<td class="text-center" data-ng-bind="objItem.clubCode">Club</td>
									<td class="" data-ng-bind="objItem.vesselName"></td>
									<td class="text-center" data-ng-bind="objItem.grt">GRT</td>
									<td class="" data-ng-bind="objItem.noOfDays"></td>
									<td class="text-center" data-ng-bind="objItem.valueFdnd">Value
										for FD&D</td>
									<td class="text-center" data-ng-bind="objItem.valueBunker">Value
										for Bunker</td>
									<td class="text-center" data-ng-bind="objItem.ratePni">Rate
										for P&I</td>
									<td class="text-center" data-ng-bind="objItem.rateDthhnm">Rate
										for DTH/H&M</td>
									<td class="text-center" data-ng-bind="objItem.rateBunker">Rate
										for Bunker</td>
									<td class="text-center" data-ng-bind="objItem.premiumPni">Premium
										for P&I</td>
									<td class="text-center" data-ng-bind="objItem.premiumDthhnm">Premium
										for DTH/H&M</td>
									<td class="text-center" data-ng-bind="objItem.premiumFdnd">Premium
										for FD&D</td>
									<td class="text-center" data-ng-bind="objItem.premiumBunker">Premium
										for Bunker</td>
									<td class="" data-ng-bind="objItem.sum"></td>
									<td class="text-right" data-ng-bind="objItem.totalPremium"></td>
									<!-- <td class="text-right" data-ng-bind="objItem.quarter1"></td>
									<td class="text-right" data-ng-bind="objItem.quarter2"></td>
									<td class="text-right" data-ng-bind="objItem.quarter3"></td>
									<td class="text-right" data-ng-bind="objItem.quarter4"></td> -->
								</tr>
							</tbody>
						</table>
					</div>
					<br> <br>
					<!-- <div class="row book-widget-row">
						<div class="col-md-12">
							<div class="form-group">
								<label class="col-sm-6 control-label text-right">Period</label>
								<div class="col-sm-2">
									<selectivity list="periodList" property="lohApproval.period"></selectivity>
								</div>
							</div>
						</div>
					</div> -->
					<!-- <div style="width: 100%; margin-left: 10%; margin-top: 3%">
						<div style="width: 80%" align="center">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer"
								style="border: 0px solid Red">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_1" style="border: 0px solid Red"><label
											class="i-checks m-b-none"> Select </label>
										<th class="width_15 text-center">Vessel Name</th>
										<th class="width_15 text-center">Type</th>
										<th class="width_20 text-center">Date</th>
										<th class="width_15 text-center">Invoice No</th>
										<th class="width_10 text-center">Calc. Amount</th>
										<th class="width_10 text-center">Actual Amount</th>
										<th class="width_10 text-center">Instalment</th>
										<th class="text-center width_10">Remarks</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">


									<tr>
										<td class="width_1"><label class="i-checks m-b-none"><input
												type="checkbox" ng-model="clPeriodListDtl.select"><i></i></label>
										</td>
										<td class="width_20"><select
											class="form-control input-sm" id="vesselName"
											name="vesselName" data-ng-model="clPeriodListDtl.vesselName"
											ng-options="y for y in vesselNamelist"></select></td>
										<td class="text-center width_15">
											<select class="form-control input-sm" id="quarter" name="quarter" data-ng-model="lohApproval.period" ng-options="y for y in periodList"></select>
											<selectivity id="quarter" name="quarter" list="periodList"
												property="clPeriodListDtl.quarter"></selectivity>
										</td>
										<td class="width_20"><ng-bs3-datepicker
												data-ng-model="clPeriodListDtl.lohDate"
												date-format="DD/MM/YYYY" name="date" friendly-name="Date"
												validation="required" /></td>
										<td class="width_10"><input type="text"
											ng-model="clPeriodListDtl.invoiceNo" class="form-control">
										</td>
										<td class="width_15">{{clPeriodListDtl.pamount | number :
											2}}</td>
										<td class="width_15"><input type="text"
											ng-model="clPeriodListDtl.amount" class="form-control"
											ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"
											ng-keyup="checkAMtVal(clPeriodListDtl)"></td>
										<td><selectivity list="instalment"
												property="clPeriodListDtl.instalment"></selectivity></td>
										<td class="width_15"><textarea
												class="form-control input-sm"
												data-ng-model="clPeriodListDtl.remarks"></textarea></td>
									</tr>





									
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objItem in lohPeriodListDtl">
										<td class="width_1">
												<input type="checkbox" ng-model="objItem.select"
												name="post[]"> 
												<span ng-if="objItem.lohApprovalDtlId==null"><label class="i-checks m-b-none"><input type="checkbox" ng-model="objItem.select" disabled="disabled"><i></i></label></span>
      											<span ng-if="objItem.lohApprovalDtlId!=null && objItem.lohApprovalDtlId!=0 && objItem.status == 0"><label class="i-checks m-b-none"><input type="checkbox" ng-model="objItem.select"><i></i></label></span>
      											<span ng-if="objItem.lohApprovalDtlId!=null && objItem.lohApprovalDtlId!=0 && objItem.status == 1"><label class="i-checks m-b-none"><input type="checkbox"  disabled="disabled" checked="checked"><i></i></label></span>
										</td>
										<td class="width_8" data-ng-bind="objItem.vesselName"></td>
										<td class="width_5">
										<span ng-if="objItem.status == 0">
											<ng-bs3-datepicker
												data-ng-model="objItem.lohDate" date-format="DD/MM/YYYY"
												name="date" friendly-name="Date" validation="required" /></span>
										<span ng-if="objItem.status == 1">
											<ng-bs3-datepicker ng-disabled="true"
												data-ng-model="objItem.lohDate" date-format="DD/MM/YYYY"
												name="date" friendly-name="Date" validation="required" /></span>
										</td>
										<td class="width_8">
										<span ng-if="objItem.status == 0">
										<input type="text"
											ng-model="objItem.invoiceNo" class="form-control"></span>
											<span ng-if="objItem.status == 1">
										<input type="text" ng-disabled="true"
											ng-model="objItem.invoiceNo" class="form-control"></span>
											</td>
										<td class="width_12" data-ng-bind="objItem.pamount | number : 2"></td>
										<td class="width_10"><span ng-if="objItem.status == 0" ><input type="text"
											ng-model="objItem.amount" class="form-control" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"></span>
											<span ng-if="objItem.status == 1"><input type="text" ng-disabled="true"
											ng-model="objItem.amount" class="form-control" ></span>
											</td>
									</tr>


								</tbody>
							</table>
						</div>
					</div> -->
				</div>
				<!-- /row -->
				<!-- <div class="form-actions">
					<div class="row">
						<div class="row text-center">
							<div class="col-md-3 pull-right">
							<button class="btn btn-success" type="button" ng-click="save()">
								<i class="fa fa-save"></i> Save
							</button>

							<button ng-model="add" class="btn btn-success" ng-if="!isEdit"
								class="btn btn-success" ng-click="fileUpload()">
								<i class="fa fa-upload"></i> File Upload
							</button>
							<a id="tbPdfExport" stype="display:none"
								href="assets/docs/CL_SAMPLE.xlsx" download="CL_SAMPLE.xlsx"></a>

							<button class="btn btn-success" type="button"
								ng-click="approvedList()">Confirmed Invoices</button>
						</div>
					</div>
				</div> -->
			</form>

			<%-- <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
   </form> --%>
		</div>
		<!-- /panel-body -->

		<!-- wrapper-md -->
	</div>
	<!-- Panel Body close -->


	<!-- <div ng-if="lohApprovedDetailList!=null && lohApprovedDetailList.length>0"  class="panel panel-default panel-default-form ">
		<div class="panel-body">

			<div style="width: 100%; margin-left: 5%; margin-top: 3%">
				<div style="width: 90%" align="center">
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer"
						style="border: 0px solid Red">
						<thead class="dataTables-Main-Head">
							<tr>
																		<th class="width_5">Id</th>
																		<th class="width_9">Purchase Invoice No</th>
								<th class="width_10 text-center">Vessel Name</th>
								<th class="width_10 text-center">Date</th>
								<th class="width_5 text-center">Type</th>
								<th class="width_3 text-center">Installment</th>
								<th class="width_9 text-center">Invoice No</th>
								<th class="width_9 text-center">Actual Amount</th>
								<th class="text-center width_8">Remarks</th>
								<th class="text-center width_2">Actions</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">


							<tr ng-repeat="objItem in lohApprovedDetailList">
																	<td class="width_1">{{objItem.id}}</td>
																		<td class="width_9">{{objItem.purchaseInvNO}}</td>
								<td class="width_10">{{objItem.vesselName}}</td>
								<td class="width_10"><ng-bs3-datepicker
										data-ng-model="objItem.lohDate" date-format="DD/MM/YYYY"
										name="date" friendly-name="Date" validation="required" /></td>
								<td class="">{{objItem.quarter}}</td>
								<td class="">{{objItem.instalment}}</td>
								<td class=""><input type="text"
									ng-model="objItem.invoiceNo" class="form-control"></td>
								<td class=""><input type="text" ng-model="objItem.amount"
									class="form-control" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$">
								</td>
								<td class=""><textarea class="form-control input-sm"
										data-ng-model="objItem.remarks"></textarea></td>
								<td class="td-actions text-center width_2 text-nowrap">
								<span
									style="display: inline-block; margin: 2px;"> <i
										class="fa fa-trash-o text-danger-dker text input-sm"
										data-ng-click="deleteRow(objItem)" title="Delete"></i>
								</span>
								<span
									style="display: inline-block; margin: 2px;"> <i
										class="fa fa-info-circle text-success text input-sm"
										data-ng-click="popInfo(objItem)" title="Info"></i>
								</span><span
									style="display: inline-block; margin: 2px;"> <i
										class="fa  fa-pencil text-success text input-sm"
										data-ng-click="updateRow(objItem)" title="Update"></i>
								</span> <span title="Approve"
									class="edit-button  padding-right-5 ng-scope"
									data-ng-click="AprrovePi(objItem)"> <i
										class="fa  fa-check-circle text-dark text"></i>
								</span> <span title="send Mail"
									class="tool-tip-span font-blue padding-right-5 ng-scope"
									data-ng-click="sendMail(objItem)"> <i
										class="fa  fa-inbox text-dark text"></i>
								</span></td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
		</div>
	</div> -->

	<!-- <div ng-if="lohApprovedDetailList==null || lohApprovedDetailList.length==0" class="panel panel-default panel-default-form ">
		<div class="panel-body">

			<div style="width: 100%; margin-left: 5%; margin-top: 3%">
				<div style="width: 90%" align="center">
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer"
						style="border: 0px solid Red">
						<thead class="dataTables-Main-Head">
							<tr>
																		<th class="width_5">Id</th>
																		<th class="width_9">Purchase Invoice No</th>
								<th class="width_10 text-center">Vessel Name</th>
								<th class="width_10 text-center">Date</th>
								<th class="width_5 text-center">Type</th>
								<th class="width_3 text-center">Instalment</th>
								<th class="width_9 text-center">Invoice No</th>
								<th class="width_9 text-center">Actual Amount</th>
								<th class="text-center width_8">Remarks</th>
								<th class="text-center width_2">Actions</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">


							<tr ng-repeat="objItem3 in lohApprovedDetailListFull">
																	<td class="width_1">{{objItem.id}}</td>
																		<td class="width_9">{{objItem.purchaseInvNO}}</td>
								<td class="width_10">{{objItem3.vesselName}}</td>
								<td class="width_10"><ng-bs3-datepicker
										data-ng-model="objItem3.lohDate" date-format="DD/MM/YYYY"
										name="date" friendly-name="Date" validation="required" /></td>
								<td class="">{{objItem3.quarter}}</td>
								<td class="">{{objItem3.instalment}}</td>
								<td class=""><input type="text"
									ng-model="objItem3.invoiceNo" class="form-control"></td>
								<td class=""><input type="text" ng-model="objItem3.amount"
									class="form-control" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$">
								</td>
								<td class=""><textarea class="form-control input-sm"
										data-ng-model="objItem3.remarks"></textarea></td>
								<td class="td-actions text-center width_2 text-nowrap"><span
									style="display: inline-block; margin: 2px;"> <i
										class="fa  fa-pencil text-success text input-sm"
										data-ng-click="updateRow(objItem3)" title="Update"></i>
								</span> <span title="Approve"
									class="edit-button  padding-right-5 ng-scope"
									data-ng-click="AprrovePi(objItem3)"> <i
										class="fa  fa-check-circle text-dark text"></i>
								</span> <span title="send Mail"
									class="tool-tip-span font-blue padding-right-5 ng-scope"
									data-ng-click="sendMail(objItem3)"> <i
										class="fa  fa-inbox text-dark text"></i>
								</span></td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
		</div>
	</div> -->

	<div class="table-responsive " style="border: 0px solid red"
		st-table="displayedCollection1" st-safe-src="rowCollectionFull">
		<table
			class="table table-striped b-t b-light table-hover dataTable no-footer"
			style="border: 0px solid Red">
			<thead class="dataTables-Main-Head">
				<tr>
					<!-- 								<th class="width_20 text-center" rowspan="2">Insurance type ID</th> -->
					<th class="width_20 text-center" rowspan="2">Club</th>
					<th class="width_20 text-center" rowspan="2">Vessel Name</th>
					<th class="width_20 text-center" rowspan="2">GRT</th>
					<th class="width_10 text-center" rowspan="2">No of Days</th>
					<th class="width_10 text-center" rowspan="2">Value for FD&D</th>
					<th class="width_10 text-center" rowspan="2">Value for Bunker</th>
					<th class="width_10 text-center" rowspan="2">Rate for P&I</th>
					<th class="width_10 text-center" rowspan="2">Rate for DTH/H&M</th>
					<th class="width_10 text-center" rowspan="2">Rate for Bunker</th>
					<th class="width_10 text-center" rowspan="2">Premium for P&I</th>
					<th class="width_10 text-center" rowspan="2">Premium for
						DTH/H&M</th>
					<th class="width_10 text-center" rowspan="2">Premium for FD&D</th>
					<th class="width_10 text-center" rowspan="2">Premium for
						Bunker</th>
					<th class="width_10 text-center" rowspan="2">Sum</th>
					<th class="width_10 text-center" rowspan="2">Premium</th>
					<!-- <th class="width_40 text-center" colspan="4">Due Period</th> -->

				</tr>
				<!-- <tr>
					<th class="width_16 text-center">Quarter-1</th>
					<th class="width_16 text-center">Quarter-2</th>
					<th class="width_16 text-center">Quarter-3</th>
					<th class="width_16 text-center">Quarter-4</th>
				</tr> -->
			</thead>
			<tbody class="dataTables-Main-Body">
				<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
					ng-repeat="objItem1 in displayedCollection1">
					<!-- 									<td class="text-center" data-ng-bind="objItem.insuranceTypeId">Insurance type ID</td> -->
					<td class="text-center" data-ng-bind="objItem1.clubCode">Club</td>
					<td class="" data-ng-bind="objItem1.vesselName"></td>
					<td class="text-center" data-ng-bind="objItem1.grt">GRT</td>
					<td class="" data-ng-bind="objItem1.noOfDays"></td>
					<td class="text-center" data-ng-bind="objItem1.valueFdnd">Value
						for FD&D</td>
					<td class="text-center" data-ng-bind="objItem1.valueBunker">Value
						for Bunker</td>
					<td class="text-center" data-ng-bind="objItem1.ratePni">Rate
						for P&I</td>
					<td class="text-center" data-ng-bind="objItem1.rateDthhnm">Rate
						for DTH/H&M</td>
					<td class="text-center" data-ng-bind="objItem1.rateBunker">Rate
						for Bunker</td>
					<td class="text-center" data-ng-bind="objItem1.premiumPni">Premium
						for P&I</td>
					<td class="text-center" data-ng-bind="objItem1.premiumDthhnm">Premium
						for DTH/H&M</td>
					<td class="text-center" data-ng-bind="objItem1.premiumFdnd">Premium
						for FD&D</td>
					<td class="text-center" data-ng-bind="objItem1.premiumBunker">Premium
						for Bunker</td>
					<td class="" data-ng-bind="objItem1.sum"></td>
					<td class="text-right" data-ng-bind="objItem1.totalPremium"></td>
					<!-- <td class="text-right" data-ng-bind="objItem1.quarter1"></td>
					<td class="text-right" data-ng-bind="objItem1.quarter2"></td>
					<td class="text-right" data-ng-bind="objItem1.quarter3"></td>
					<td class="text-right" data-ng-bind="objItem1.quarter4"></td> -->
				</tr>
			</tbody>
		</table>
	</div>



</div>
<script type="text/ng-template" id="fileUpload">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
<a ng-click="downloadFile()">Download sample file </a>
   <button class="btn btn-info" type="button" ng-click="fileupload()">Upload</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
 <script type="text/ng-template" id="clPop">

<div class="modal-header"> Booking Summary Details </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
		     	<tr ng-if="summaryReportList.length > 0">
		         <th class="width_6"  data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
		         </tr>
		     </thead>
	     
	     	<tbody class="tr-tbody" ng-repeat="bookingSummary in lBookingSummary" ng-init="$rowIndex = $index" ng-if="lBookingSummary.length > 0">
		      <tr>
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in bookingHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span>{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
		    
	     	</tbody>
		    <tbody ng-repeat="bookingSummary in lBookingSummary" ng-if="lBookingSummary.length < 0">
		       <tr>
		       <td colspan="6" class="text-center">No Records Found</td>
		       </tr>
		    </tbody>
		   
	   </table>
   </div> 
  </div>
 </div> 
</div>
<div class="modal-footer">

 
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>