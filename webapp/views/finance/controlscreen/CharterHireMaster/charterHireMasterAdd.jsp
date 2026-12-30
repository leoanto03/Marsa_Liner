<style>
.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>

	
		<!-- <div class="panel-heading panel-heading-form font-bold"> -->


			<!-- <ol class="breadcrumb inline-block padding-left-10">
				<li><a>Finance</a></li>
				<li><a x-ui-sref="app.finance.controlScreen">Control Screen</a></li>
				<li><a
					x-ui-sref="app.operations.voyage.charterhiremasterlist"> JV CharterHire</a></li>
				<li data-ng-if="!isEdit"><a x-ui-sref="">Add</a></li>
				<li data-ng-if="isEdit"><a x-ui-sref="">Edit</a></li>
			</ol> -->
	
<!--   <tabset justified="true" class="tab-container"> 
  <tab heading="CHARTER HIRE MASTER" > </tab>  
    <tab heading="INSURANCE MASTER" > </tab>  
  </tabset> -->
  <div class="wrapper-md">
   <div class="panel panel-default panel-default-form">
   <div class="panel-heading panel-heading-form font-bold">


			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operations</a></li>
				<li><a x-ui-sref="app.finance.controlScreen">Voyage</a></li>
				<li><a
					x-ui-sref="app.operations.voyage.charterhiremasterlist"> JV CharterHire</a></li>
				<li data-ng-if="!isEdit"><a x-ui-sref="">Add</a></li>
				<li data-ng-if="isEdit"><a x-ui-sref="">Edit</a></li>
			</ol>
  <%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
 </div>
<!--    <tabset justified="true" class="tab-container"> 
   <tab heading="CHARTER HIRE MASTER" >   -->
    <tabset justified="true" class="tab-container">
  <tab heading="{{tabs[0].title}}">
		<div class="panel-body">
			<form novalidate name="charterHireForm" method="POST"
				class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-lg-12">
						<fieldset>
							<div class="col-lg-6">
								<div class="form-group">
									<label class="col-md-4 control-label"> Vessel Name <span
										class="red">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="Vessellist"
											property="charterHireHDRBean.vesselCode" id="vesselCode"></selectivity>

									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Charterer Name <span
										class="red">*</span>
									</label>
									<div class="col-md-5 inputGroupContainer">
										<div class="input-group">
											<input type="text" class="form-control input-sm"
												id="txtClaimVessel" name="Charter Name"
												ng-model="charterHireHDRBean.chartererCode"
												validation="required" friendly-name="Charter Name"
												typeahead="ac.id as ac.text for ac in charterNameList| filter:$viewValue |limitTo:10"
												typeahead-min-length='1'
												typeahead-input-formatter="fetchSelectedCharterhireName($model,charterHireHDRBean)" />

											<span class="input-group-addon add-on input-sm"
												ng-click="addCharterHireName(charterHireHDRBean.chartererCode)">
												<span class="fa fa-plus"></span>
											</span>
										</div>

									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Currency <span
										class="red">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="CurrencyList"
											property="charterHireHDRBean.currencyCode"
											ng-model="charterHireHDRBean.currencyCode"
											friendly-name="Currency Code" name="currencyCode"
											id="currencyCode" form-name="charterHireForm"
											validation="required"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Charter
										Period(Min) <span class="red">*</span>
									</label>
									<div class="col-md-5">
										<select class="input-md  width_48"
											ng-model="charterHireHDRBean.charterPeriodMinType"
											validation="required" friendly-name="Charter Period Min Type"
											name="charterPeriodMinType"
											ng-options="periodType.id as periodType.text for periodType in periodTypes"
											ng-change="changeMin(charterHireHDRBean.charterPeriodMinType)">
										</select> <select class="input-md width_48"
											ng-model="charterHireHDRBean.charterPeriodMinCount"
											validation="required"
											friendly-name="Charter Period Min Count"
											name="charterPeriodMinCount"
											ng-options="minValue as minValue for minValue in minValues">
										</select>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Charter
										Period(Max) <span class="red">*</span>
									</label>
									<div class="col-md-5">
										<select class="input-md  width_48"
											ng-model="charterHireHDRBean.charterPeriodMaxType"
											validation="required" friendly-name="Charter Period Max Type"
											name="charterPeriodMaxType"
											ng-options="periodType.id as periodType.text for periodType in periodTypes"
											ng-change="changeMax(charterHireHDRBean.charterPeriodMaxType)">
										</select> <select class="input-md width_48"
											ng-model="charterHireHDRBean.charterPeriodMaxCount"
											validation="required"
											friendly-name="Charter Period Max Count"
											name="charterPeriodMaxCount"
											ng-options="minValue as minValue for minValue in maxValues">
										</select>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Off Hire Date </label>
									<div class="col-md-5">
										<bootstrapdatetimepicker
											data-ng-model="charterHireHDRBean.offHireDate"
											property="charterHireHDRBean.offHireDate" name="offHireDate"
											id="offHireDate"></bootstrapdatetimepicker>

									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Off Hire HFO Qty
									</label>
									<div class="col-md-5">
										<input type="text" class="text-right form-control input-sm"
											name="offHireHfoQty"
											ng-model="charterHireHDRBean.offHireHfoQty"
											friendly-name="Off Hire HFO Qty" validation="numeric"
											placeholder="0.00">
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Off Hire MGO Qty
									</label>
									<div class="col-md-5">
										<input type="text" class="text-right form-control input-sm"
											name="offHireMgoQty"
											ng-model="charterHireHDRBean.offHireMgoQty"
											friendly-name="Off Hire MGO Qty" validation="numeric"
											placeholder="0.00">
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Off Hire HFO
										Price </label>
									<div class="col-md-5">
										<input type="text" class="text-right form-control input-sm"
											name="offHireHfoPrice"
											ng-model="charterHireHDRBean.offHireHfoPrice"
											friendly-name="Off Hire HFO Qty" validation="numeric"
											placeholder="0.00">
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Off Hire MGO
										Price </label>
									<div class="col-md-5">
										<input type="text" class="text-right form-control input-sm"
											name="offHireMgoPrice"
											ng-model="charterHireHDRBean.offHireMgoPrice"
											friendly-name="Off Hire MGO Price" validation="numeric"
											placeholder="0.00">
									</div>
								</div>

							</div>
							<div class="col-lg-6">
								<div class="form-group ">
									<label class="col-md-4 control-label"></label> <label
										class="control-label col-md-offset-1 "></label>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Vessel Owner 
									</label>
									<div class="col-md-5 ">
										<input type="text" class="form-control" name="owner"
											style="pointer-events: none;"
											ng-model="charterHireHDRBean.owner" readonly>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Exchange Rate <span
										class="red">*</span>
									</label>
									<div class="col-md-5">
										<input type="text" class="text-right form-control input-sm"
											style="pointer-events: none;" name="exchangeRate"
											friendly-name="Exchange Rate" validation="required"
											ng-model="charterHireHDRBean.exchangeRate">
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> On Hire Date </label>
									<div class="col-md-5">
										<!-- <bootstrapdatetimepicker data-ng-model="charterHireHDRBean.onHireDate" property="charterHireHDRBean.onHireDate" name="onHireDate" id="onHireDate" friendly-name=" On Hire Date" validation="required" /> -->
										<bootstrapdatetimepicker
											data-ng-model="charterHireHDRBean.onHireDate"
											property="charterHireHDRBean.onHireDate" id="onHireDate"
											name="onHireDate" form-name="charterHireForm"></bootstrapdatetimepicker>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> On Hire HFO Qty
									</label>
									<div class="col-md-5">
										<input type="text" class="text-right form-control input-sm"
											ng-model="charterHireHDRBean.onHireHfoQty"
											name="onHireHfoQty" friendly-name="On Hire HFO Qty"
											validation="numeric" placeholder="0.00">
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> On Hire MGO Qty
									</label>
									<div class="col-md-5">
										<input type="text" class="text-right form-control input-sm"
											ng-model="charterHireHDRBean.onHireMgoQty"
											name="onHireMgoQty" friendly-name="On Hire MGO Qty"
											validation="numeric" placeholder="0.00">
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> On Hire HFO
										Price </label>
									<div class="col-md-5">
										<input type="text" class="text-right form-control input-sm"
											ng-model="charterHireHDRBean.onHireHfoPrice"
											name="onHireHfoPrice" friendly-name="On Hire HFO Price"
											validation="numeric" placeholder="0.00">
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> On Hire MGO
										Price </label>
									<div class="col-md-5">
										<input type="text" class="text-right form-control input-sm"
											ng-model="charterHireHDRBean.onHireMgoPrice"
											name="onHireMGoPrice" friendly-name="On HireMGO Price"
											validation="numeric" placeholder="0.00">
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Add Comm 2.5 % <span
										class="red">*</span>
									</label>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" name="addComm"
											friendly-name="Add Comm" value="YES"
											ng-model="charterHireHDRBean.addComm" validation="required">
											<i></i> YES
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" name="addComm"
											friendly-name="Add Comm" value="NO"
											ng-model="charterHireHDRBean.addComm" validation="required">
											<i></i> NO
										</label>
									</div>
								</div>

							</div>
						</fieldset>
					</div>
				</div>


				<div ng-repeat="(tIndex,table) in charterHireHDRBean.tables">

					<table class="table table-striped b-t b-light">
						<thead>
							<tr style="background-color: #eee;">
						<th class="text-center padding-both-side-2" style="width: 180px;">From
							Date</th>
						<th class="text-center padding-both-side-2" style="width: 180px;">To
							Date</th>
						<th class="text-center padding-both-side-2">Charter Hire
							Amount</th>
							<th class="text-center padding-both-side-2">Add Comm.</th>
<!-- 						<th class="text-center padding-both-side-2">JV Charter Hire -->
<!-- 							Amount</th> -->
						<!-- <th class="text-center padding-both-side-2">Cevll</th> -->
						<th class="text-center padding-both-side-2">Communictaion</th>
						<th class="text-center padding-both-side-2">E/V/R</th>
						<th class="text-center padding-both-side-2">Victualing</th>
						<th class="text-center padding-both-side-2">Lashing</th>
							<th class="text-center padding-both-side-2">Others</th>
						<!-- <th class="text-center padding-both-side-2">Owners Expenses</th>
		      <th class="text-center padding-both-side-2">CEV/LL</th> -->
						<th class="text-center">Action</th>
					</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in table.row">
						 <input type="hidden"  ng-model="row.status" name="status"  />
						
							<tr>
<!-- <td>{{row.status}}</td> -->
								<td class="padding-both-side-2">
									<div class="input-group input-append date"
										id="subValidfromDate{{trIndex}}" ng-readonly="row.status  === 'A'">
										<input type="text" class="form-control input-sm"
											name="fromDate" id="fromDate{{trIndex}}"
											ng-model="row.fromDate" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar" ng-readonly="row.status  === 'A'"></span>
										</span>
									</div>
								</td>
								<td class="padding-both-side-2">
									<div class="input-group input-append date"
										id="subValidToDate{{trIndex}}" ng-readonly="row.status  === 'A'">
										<input type="text" class="form-control input-sm" name="toDate"
											id="toDate{{trIndex}}" ng-model="row.toDate"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar" ng-readonly="row.status  === 'A'"></span>
										</span>
									</div>
								</td>

								<td class="padding-both-side-2"><input type="text"
									class="text-right form-control input-sm"
									name="charterHireAmount" ng-model="row.charterHireAmount"
									placeholder="0.00" allowNumberswithDecimal ng-disabled="row.status  === 'A'"></td>
									<td class="padding-both-side-2" >
									<input type="text"
									class="text-right form-control input-sm"
									ng-model="row.addComm" placeholder="0.00"
									allowNumberswithDecimal ng-disabled="row.status  === 'A'"></td>
<!-- 								<td class="padding-both-side-2"><input type="text" -->
<!-- 									class="text-right form-control input-sm" -->
<!-- 									ng-model="row.jvCharterHireAmount" value="0" -->
<!-- 									allowNumberswithDecimal></td> -->
							<!-- 	<td class="padding-both-side-2"><input type="text"
									class="text-right form-control input-sm" ng-model="row.cevll"
									placeholder="0.00" allowNumberswithDecimal></td> -->
									
								<td class="padding-both-side-2"><input type="text"
									class="text-right form-control input-sm" ng-model="row.communication"
									placeholder="0.00" allowNumberswithDecimal ng-disabled="row.status  === 'A'"></td>
									
									<td class="padding-both-side-2"><input type="text"
									class="text-right form-control input-sm" ng-model="row.entertainment"
									placeholder="0.00" allowNumberswithDecimal ng-disabled="row.status  === 'A'"></td>
									
										<td class="padding-both-side-2"><input type="text"
									class="text-right form-control input-sm" ng-model="row.lashing"
									placeholder="0.00" allowNumberswithDecimal ng-disabled="row.status  === 'A'"></td>
									
										<td class="padding-both-side-2"><input type="text"
									class="text-right form-control input-sm" ng-model="row.victualing"
									placeholder="0.00" allowNumberswithDecimal ng-disabled="row.status  === 'A'"></td>
									
										<td class="padding-both-side-2"><input type="text"
									class="text-right form-control input-sm" ng-model="row.others"
									placeholder="0.00" allowNumberswithDecimal ng-disabled="row.status  === 'A'"></td>	
										
								<td class="td-actions text-center"><span
									style="display: inline-block; margin: 2px;"> <i
										class="fa  fa-trash-o text-danger text"
										data-ng-click="removeRowForm(table,$index)"></i>
								</span> </td>


							</tr>
						</tbody>
					</table>
					<button ng-click="addRow(table)" class="btn btn-primary"
						type="button">
						<i class="fa fa-plus"></i> Add Row
					</button>



				</div>
				<div class="row">
					<div class="col-lg-12">
						<div class="form-group">
							<label class="col-md-4 control-label"> Bunker Remarks <span
								class="red">*</span>
							</label>
							<div class="col-md-5">
								<textarea rows="3" cols="43" name="bunkerRemarks"
									friendly-name="Bunker Details" validation="required"
									ng-model="charterHireHDRBean.bunkerRemarks"></textarea>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> Owner Bank Details
								<span class="red">*</span>
							</label>
							<div class="col-md-5">
								<textarea rows="3" cols="43" name="OwnerBankDetails"
									friendly-name="Owner Bank Details" validation="required"
									ng-model="charterHireHDRBean.ownerBankDetails"></textarea>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-4 control-label"> General Remarks <span
								class="red">*</span>
							</label>
							<div class="col-md-5">
								<textarea rows="3" cols="43" name="GeneralRemarks"
									friendly-name="General Remarks" validation="required"
									ng-model="charterHireHDRBean.generalRemarks"></textarea>
							</div>
						</div>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" data-ng-if="!isEdit"
								data-ng-click="saveCharterHire()">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" type="button" data-ng-if="isEdit"
								data-ng-click="updateCharterHire()">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-danger"
								data-ng-click="redirectToState('app.operations.voyage.charterhiremasterlist')"
								type="button">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
</div>
</tab>
  <!-- <tab heading="INSURANCE MASTER" >   -->
  <tab heading="{{tabs[1].title}}" active="tabs[1].active">
 <div class="panel-body"  ng-hide="isShow">
   
  <form class="form-horizontal" name="insuranceForm" role="form" novalidate method="POST">
   <div class="row">
  <!--  <input type="text" class="form-control width_15 b-none bold m-n-auto text-center input-sm padding-top-10" ng-model="row.tabNo" name="Tab No" readonly />
   <input type="text" class="form-control width_15 b-none bold m-n-auto text-center input-sm" ng-model="row.charterHireCode" name="Charter Hire Code" readonly />     -->
    <div class="col-sm-12 col-md-12">
     <div class="table-responsive " style="border: 0px solid red">
      <!-- <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border: 0px solid Red"> -->
      <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
       <thead class="dataTables-Main-Head">
        <tr>
         <th class="text-center width_15">Type</th>
         <th class="text-center width_15">Period From</th>
         <th class="text-center width_15">Period To</th>
         <th class="text-center width_10">Amount</th>
         <th class="text-center width_15">Invoice No</th>
         <th class="text-center width_10">Allocation Type</th>
         <th class="text-center width_18">Remarks</th>
         <th class="text-center width_2">Delete</th>
        </tr>
       </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="insuranceBean in lVAInsuranceBean | filter:filterDeleted">
        <td>
         <select class="form-control input-sm" ng-model="insuranceBean.insuranceType" name="insuranceType" friendly-name="Insurance Type"
          validation="required" ng-options="insuranceType.id as insuranceType.text for insuranceType in insuranceTypeList">
         </select>
        </td>
        <td>
         <ng-bs3-datepicker data-ng-model="insuranceBean.periodFrom" id="PeriodFrom" name="PeriodFrom" friendly-name="Period From" validation="required" />
        </td>
        <td>
         <ng-bs3-datepicker data-ng-model="insuranceBean.periodTo" id="PeriodTo" name="PeriodTo" friendly-name="Period To" validation="required" />
        </td>
        <td>
         <input type="text" class="form-control input-sm  text-right" ng-model="insuranceBean.amount" name="amount" friendly-name="Amount"
          validation="required|numeric" />
        </td>
        <td>
         <input type="text" class="form-control input-sm" ng-model="insuranceBean.invoiceNo" name="invoiceNo" friendly-name="Invoice No"
          validation="required" />
        </td>
        <td>
         <select class="form-control input-sm" ng-model="insuranceBean.allocationTypeCode" name="allocationTypeCode"
          friendly-name="Allocation Type" validation="required"
          ng-options="allocationTypeBean.allocationTypeCode as allocationTypeBean.allocationTypeName for  allocationTypeBean in lAllocationTypeBean">
         </select>
        </td>
        <td>
         <input type="text" class="form-control input-sm" ng-model="insuranceBean.remarks" name="remarks" friendly-name="Remarks"
          validation="required" />
        </td>
        <td class="td-actions text-center">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteInsRow(insuranceBean)"></i>
         </span>
        </td>
       </tr>
      </tbody>
     </table>
    </div>
   </div>
  </div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12" id="draft">
     <button class="btn btn-info" ng-click="addInsRow()" tooltip="Add Row" type="button" >
      <i class="fa fa-plus"></i>
      Add
     </button>
     <button class="btn btn-success" type="submit" ng-click="saveInsurance(insuranceForm)">
      <i class="fa fa-save"></i>
      Save
     </button>
     <!-- <button class="btn btn-danger" ng-click="redirectToState('app.operations.postfixture.list')" type="button">
      <i class="fa fa-close"></i>
      Cancel
     </button> -->
     </div>
    </div>
   </div>
  </form>
 </div>
 </tab>
</tabset>
	<div class="row">
		<div class="col-sm-12 col-md-12 col-lg-12">
			<span class="padding-left-10"> <a
				class="btn btn-primary btn-sm" data-ng-click="algorithmView()">
					Algorithm </a>
			</span>
		</div>
	</div>
</div>
<script type="text/ng-template" id="algorithmModal">
<div class="modal-header"> Charter Hire Master Algorithm </div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title='Charter Hire Master Algorithm' class='' 
        width='625' height='500' src='assets/algorithm_Docs/Charter_Hire_Master_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script>
