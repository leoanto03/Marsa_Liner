 
	<div class="panel-body">
	  
	 <form class="form-horizontal" name="insuranceForm" role="form" novalidate method="POST">
	  <div class="row">
	  <input type="text" class="form-control width_15 b-none bold m-n-auto text-center input-sm padding-top-10" ng-model="row.tabNo" name="Tab No" readonly />
	  <input type="text" class="form-control width_15 b-none bold m-n-auto text-center input-sm" ng-model="row.charterHireCode" name="Charter Hire Code" readonly />	  	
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
	      <tbody class="dataTables-Main-Body" ng-repeat="(trIndex,insuranceBean)  in charterHireHDRDynamicBean.charterHirDynObj[$index].lVAInsuranceBean | filter:filterDeleted">	      
	       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
	       
	        <input type="hidden"  ng-model="insuranceBean.vesselApprovalId" name="vesselApprovalId"  />
	        <td>
	         <select class="form-control input-sm" ng-model="insuranceBean.insuranceType" name="insuranceType" friendly-name="Insurance Type" ng-disabled="insuranceBean.vesselApprovalId  === 0"
	          validation="required" ng-options="insuranceType.id as insuranceType.text for insuranceType in insuranceTypeList">
	         </select>
	        </td>
	        <td>
	         <ng-bs3-datepicker data-ng-model="insuranceBean.periodFrom" name="PeriodFrom" friendly-name="Period From" validation="required"   ng-disabled="insuranceBean.vesselApprovalId  === 0"/>
	        </td>
	        <td>
	         <ng-bs3-datepicker data-ng-model="insuranceBean.periodTo" name="PeriodTo" friendly-name="Period To" validation="required"   ng-disabled="insuranceBean.vesselApprovalId  === 0"/>
	        </td>
	        <td>
	         <input type="text" class="form-control input-sm  text-right" ng-model="insuranceBean.amount" name="amount" friendly-name="Amount"
	          validation="required|numeric"   ng-readonly="insuranceBean.vesselApprovalId  === 0 "/>
	        </td>
	        <td>
	         <input type="text" class="form-control input-sm" ng-model="insuranceBean.invoiceNo" name="invoiceNo" friendly-name="Invoice No"
	          validation="required" ng-readonly="insuranceBean.vesselApprovalId  === 0"/>
	        </td>
	        <td>
	         <select class="form-control input-sm" ng-model="insuranceBean.allocationTypeCode" name="allocationTypeCode"
	          friendly-name="Allocation Type" validation="required"  ng-disabled="insuranceBean.vesselApprovalId  === 0"
	          ng-options="allocationTypeBean.allocationTypeCode as allocationTypeBean.allocationTypeName for  allocationTypeBean in lAllocationTypeBean">
	         </select>
	        </td>
	        <td>
	         <input type="text" class="form-control input-sm" ng-model="insuranceBean.remarks" name="remarks" friendly-name="Remarks"
	          validation="required" ng-readonly="insuranceBean.vesselApprovalId  === 0"/>
	        </td>
	        <td class="td-actions text-center">
	         <span>
	          <i class="fa fa-trash-o text-danger-dker text" ng-if="insuranceBean.vesselApprovalId !== 0" data-ng-click="deleteInsRow(insuranceBean)"></i>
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
	     <button class="btn btn-info" ng-click="addInsuranceRow(charterHireHDRDynamicBean.charterHirDynObj[$index],row.tabNo)" tooltip="Add Row" type="button" >
	      <i class="fa fa-plus"></i>
	      Add
	     </button>
	     <button class="btn btn-success" type="submit" ng-disabled="insSaving" ng-click="saveInsurance(insuranceForm,charterHireHDRDynamicBean.charterHirDynObj[$index])">
	      <i class="fa fa-save"></i>
	      Save
	     </button>
	     <button class="btn btn-danger" ng-click="redirectToState('app.operations.charterhirestatement.list')" type="button">
	      <i class="fa fa-close"></i>
	      Cancel
	     </button>
	    </div>
	   </div>
	  </div>
	 </form>
	</div>
	