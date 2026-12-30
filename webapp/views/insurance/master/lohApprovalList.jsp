<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="lohApprovalForm" method="post" class="form-horizontal"
				novalidate>
				<div>
				<div class="row book-widget-row">
   	   	<div class="col-md-12 padding-top-20 padding-bottom-20">
		<div class="col-md-4 "></div>
	  	<div class="col-md-4 ">
	     <div class="form-group">
	      <div class="col-md-6 text-right">Year</div>
	      <div class="col-md-6">
	       <select class="form-control input-sm" data-ng-model="lohApproval.year" ng-options="y for y in yearsListDrop"></select>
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
									<th class="width_20 text-center" rowspan="2">Vessel Name</th>
									<th class="width_10 text-center" rowspan="2">Amount</th>
									<th class="width_10 text-center" rowspan="2">No of Days</th>
									<th class="width_10 text-center" rowspan="2">Rate</th>
									<th class="width_10 text-center" rowspan="2">Sum</th>
									<th class="width_10 text-center" rowspan="2">Premium</th>
									<th class="width_40 text-center" colspan="6">Due Period</th>
									
								</tr>
								<tr>
									<th class="width_16 text-center">Quarter-1</th>
									<th class="width_16 text-center">Quarter-2</th>
									<th class="width_16 text-center">Quarter-3</th>
									<th class="width_16 text-center">Quarter-4</th>
									<th class="width_16 text-center">Quarter-5</th>
									<th class="width_20 text-center">Quarter-6</th>
								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-repeat="objItem in displayedCollection">
									<td class="" data-ng-bind="objItem.vesselName"></td>
									<td class=" text-right" data-ng-bind="objItem.amount | number : 2"></td>
									<td class="" data-ng-bind="objItem.noOfDays"></td>
									<td class=" text-right" data-ng-bind="objItem.rate"></td>
									<td class="" data-ng-bind="objItem.sum"></td>
									<td class="text-right" data-ng-bind="objItem.premium"></td>
									<td class="text-right" data-ng-bind="objItem.quarter1"></td>
									<td class="text-right" data-ng-bind="objItem.quarter2"></td>
									<td class="text-right" data-ng-bind="objItem.quarter3"></td>
									<td class="text-right" data-ng-bind="objItem.quarter4"></td>
									<td class="text-right" data-ng-bind="objItem.quarter5"></td>
									<td class="text-right" data-ng-bind="objItem.quarter6"></td>
										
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
					<div style="width: 100%; margin-left: 10%; margin-top: 3%">
						<div style="width: 80%" align="center">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer"
								style="border: 0px solid Red">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_1" style="border: 0px solid Red"><label
											class="i-checks m-b-none"> Select
										</label>
										<th class="width_15 text-center">Vessel Name</th>
										<th class="width_15 text-center">Quarter</th>
										<th class="width_20 text-center">Date</th>
										<th class="width_15 text-center">Invoice No</th>
										<th class="width_10 text-center">Calc. Amount</th>
										<th class="width_10 text-center">Actual Amount</th>
										<th class="width_10 text-center" >Instalment</th>
										<th class="text-center width_10">Remarks</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
								
								
								<tr>
										<td class="width_1">
      											<label class="i-checks m-b-none"><input type="checkbox" ng-model="lohPeriodListDtl.select"><i></i></label>
										</td>
										<td class="width_20">
											<select class="form-control input-sm" id="vesselName" name="vesselName" data-ng-model="lohPeriodListDtl.vesselName" ng-options="y for y in vesselNamelist"></select>
										</td>
										<td class="text-center width_15">
							      			<!-- <select class="form-control input-sm" id="quarter" name="quarter" data-ng-model="lohApproval.period" ng-options="y for y in periodList"></select> -->
							      			<selectivity id="quarter" name="quarter" list="periodList" property="lohPeriodListDtl.quarter"></selectivity>      			
							      		</td>
										<td class="width_20">
											<ng-bs3-datepicker data-ng-model="lohPeriodListDtl.lohDate" date-format="DD/MM/YYYY" name="date" friendly-name="Date" validation="required" />
										</td>
										<td class="width_10">
											<input type="text" ng-model="lohPeriodListDtl.invoiceNo" class="form-control">
										</td>
										<td class="width_15">{{lohPeriodListDtl.pamount | number : 2}}</td>
										<td class="width_15">
												<input type="text"	ng-model="lohPeriodListDtl.amount" class="form-control" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" ng-keyup="checkAMtVal(lohPeriodListDtl)">
										</td>
														 <td>
						       		<selectivity list="instalment" property="lohPeriodListDtl.instalment"></selectivity>
						       </td> 
										<td class="width_15">
											<textarea class="form-control input-sm" data-ng-model="lohPeriodListDtl.remarks"></textarea>
										</td>
									</tr>
								
								
								
								
								
								<!-- 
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
									</tr> -->
									
									
								</tbody>
							</table>
						</div>
					</div>
				</div>
				<!-- /row -->
				<div class="form-actions">
					<div class="row">
						<div class="row text-center">
							<!-- <div class="col-md-3 pull-right"> -->
							<button class="btn btn-success" type="button"
								ng-click="save()">
								<i class="fa fa-save"></i> Save
							</button>
						<!-- 	<button class="btn btn-success" type="button"
								ng-click="approve()">
								<i class="fa fa-save"></i> Approve
							</button> -->
						</div>
					</div>
				</div>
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
	
	
	<div class="panel panel-default panel-default-form ">
		<div class="panel-body">
	
	<div style="width: 100%; margin-left: 5%; margin-top: 3%">
						<div style="width: 90%" align="center">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer"
								style="border: 0px solid Red">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_5">Id</th>
										<th class="width_10">Purchase Invoice No</th>
										<th class="width_10 text-center">Vessel Name</th>
										<th class="width_10 text-center">Date</th>
										<th class="width_5 text-center">Quarter</th>
										<th class="width_5 text-center">Instalment</th>
										<th class="width_5 text-center">Invoice No</th>
										<th class="width_5 text-center">Actual Amount</th>
										<th class="text-center width_10">Remarks</th>
										<th class="text-center width_5">Actions</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
								
								
									<tr ng-repeat="objItem in lohApprovedDetailList">
									<td class="width_1">{{objItem.id}}</td>
										<td class="width_10">{{objItem.purchaseInvNO}}</td>
										<td class="width_10">{{objItem.vesselName}}</td>
										<td class="width_10">
											<ng-bs3-datepicker data-ng-model="objItem.lohDate" date-format="DD/MM/YYYY" name="date" friendly-name="Date" validation="required" />
										</td>
											<td class="">{{objItem.quarter}}</td>
												<td class="">{{objItem.instalment}}</td>
										<td class="">
											<input type="text"	ng-model="objItem.invoiceNo" class="form-control">
										</td>
										<td class="">
											<input type="text"	ng-model="objItem.amount" class="form-control" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$">
										</td>
										<td class="">
											<textarea class="form-control input-sm" data-ng-model="objItem.remarks"></textarea>
										</td>
										 <td class="td-actions text-center width_5 text-nowrap">
								    		<span style="display: inline-block; margin: 2px;">
							        			<i class="fa  fa-pencil text-success text input-sm" data-ng-click="updateRow(objItem)" title="Update"></i>
							       			</span>
							   				<span title="Approve"  class="edit-button  padding-right-5 ng-scope" data-ng-click="AprrovePi(objItem)">
		      				   					<i class="fa  fa-check-circle text-dark text"></i>
		        							</span>
		        							<span title="send Mail" class="tool-tip-span font-blue padding-right-5 ng-scope" data-ng-click="sendMail(objItem)" >
		      				   					<i class="fa  fa-inbox text-dark text"></i>
		        							</span>		        				 
							 			</td>
									</tr>
								</tbody>
							</table>
						</div>
					</div>
	
	
	</div>
	</div>
	
	
	
	
	
	
	
</div>
