<style>
table.dataTable thead .sorting:after {
	content: "";
}

select {
	-webkit-appearance: none;
	padding: 0;
	text-indent: 8px;
	padding: 0 !important;
}

.input-group-addon {
	display: none !important;
}

.form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control
	{
	background-color: white !important;
	border: 0px !important;
}

.b-grey {
	border: 0px !important;
}
</style>


<div class="panel-body">
 <form class="form-horizontal" name="insuranceForm" role="form">
  <div class="row">
   <div class="col-sm-12 col-md-12">
    <div class="table-responsive " style="border: 0px solid red">
     <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border: 0px solid Red">
      <thead class="dataTables-Main-Head">
       <tr>
        <th class="text-center width_15">Type</th>
        <th class="text-center width_15">Period From</th>
        <th class="text-center width_15">Period To</th>
        <th class="text-center width_10">Amount</th>
        <th class="text-center width_15">Invoice No</th>
        <th class="text-center width_10">Allocation Type</th>
        <th class="text-center width_18">Remarks</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="insuranceBean in lVAInsuranceBean | filter:filterDeleted">
        <td>
         <select class="form-control input-sm" ng-model="insuranceBean.insuranceType" name="insuranceType" friendly-name="Insurance Type"
          validation="required" ng-options="insuranceType.id as insuranceType.text for insuranceType in insuranceTypeList" disabled>
         </select>
        </td>
        <td>
         <ng-bs3-datepicker data-ng-model="insuranceBean.periodFrom" disabled  name="PeriodFrom" friendly-name="Period From" validation="required" />
        </td>
        <td>
         <ng-bs3-datepicker data-ng-model="insuranceBean.periodTo" disabled name="PeriodTo" friendly-name="Period To" validation="required" />
        </td>
        <td>
         <input type="text" class="form-control input-sm  text-right" disabled ng-model="insuranceBean.amount" name="amount" friendly-name="Amount"
          validation="required" />
        </td>
        <td>
         <input type="text" class="form-control input-sm" ng-model="insuranceBean.invoiceNo" name="invoiceNo" friendly-name="Invoice No" disabled
          validation="required" />
        </td>
        <td>
         <select class="form-control input-sm" ng-model="insuranceBean.allocationTypeCode" name="allocationTypeCode"
          friendly-name="Allocation Type" validation="required" disabled
          ng-options="allocationTypeBean.allocationTypeCode as allocationTypeBean.allocationTypeName for  allocationTypeBean in lAllocationTypeBean">
         </select>
        </td>
        <td>
         <input type="text" class="form-control input-sm" ng-model="insuranceBean.remarks" name="remarks" friendly-name="Remarks"
          validation="required" disabled />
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
      <button class="btn btn-danger" ng-click="redirectToState('app.operations.charterhirestatement.list')" type="button">
      <i class="fa fa-close"></i>
      Cancel
     </button> 
    </div>
   </div>
  </div>
 </form>
</div>