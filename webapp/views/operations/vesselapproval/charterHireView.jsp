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


<div class="panel-body" style="background-color: white;">
 <form novalidate name="charterHireForm" method="POST" class="form-horizontal">
  <div class="row book-widget-row">
   <div class="col-lg-12">
    <fieldset ng-disabled="view">
     <div class="col-lg-6">
      <!-- <div class="form-group">
       <label class="col-md-4 control-label">Charter Hire Code</label>
       <label class="control-label col-md-5 text-left">{{charterHireHDRBean.charterHireCode}}</label>
      </div> -->
      <div class="form-group">
       <label class="col-md-4 control-label">
        Vessel Name
       </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.vesselName" name="vessel Name" friendly-name="Vessel Name"
         validation="required" readonly />
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Charterer Name
       </label>
       <div class="col-md-5">
        <input type="text" class="form-control input-sm" ng-model="charterHireHDRBean.chartererCode" friendly-name="Charterer Name"
         name="Charterer Name" validation="required" typeahead-min-length='1'
         typeahead="r.id as r.text for r in charterList | filter:$viewValue | limitTo:10" validation="required">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Currency
       </label>
       <div class="col-md-5">
        <!-- <selectivity list="currencyList" property="charterHireHDRBean.currencyCode"></selectivity> -->
       <select class="form-control" ng-model="charterHireHDRBean.currencyCode"
										ng-options="des.id as des.text for des in currencyList">
										<option value=""></option>
       </select>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Charter Period(Min)
       </label>
       <div class="col-md-5">
        <select class="input-md  width_48" ng-model="charterHireHDRBean.charterPeriodMinType"
         ng-options="periodType.id as periodType.text for periodType in periodTypes"
         ng-change="changeMin(charterHireHDRBean.charterPeriodMinType)">
        </select>
        <select class="input-md width_48" ng-model="charterHireHDRBean.charterPeriodMinCount"
         ng-options="minValue as minValue for minValue in minValues">
        </select>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Charter Period(Max)
       </label>
       <div class="col-md-5">
        <select class="input-md  width_48" ng-model="charterHireHDRBean.charterPeriodMaxType"
         ng-options="periodType.id as periodType.text for periodType in periodTypes"
         ng-change="changeMax(charterHireHDRBean.charterPeriodMaxType)">
        </select>
        <select class="input-md width_48" ng-model="charterHireHDRBean.charterPeriodMaxCount"
         ng-options="minValue as minValue for minValue in maxValues">
        </select>
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Off Hire Date </label>
       <div class="col-md-5">
        <ng-bs3-datepicker data-ng-model="charterHireHDRBean.offHireDate" name="offHireDate" />
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Off Hire HFO Qty </label>
       <div class="col-md-5">
        <input type="text" class="text-right form-control input-sm" name="offHireHfoQty" ng-model="charterHireHDRBean.offHireHfoQty"
         placeholder="0.00">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Off Hire MGO Qty </label>
       <div class="col-md-5">
        <input type="text" class="text-right form-control input-sm" name="offHireMgoQty" ng-model="charterHireHDRBean.offHireMgoQty"
         placeholder="0.00">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Off Hire HFO Price </label>
       <div class="col-md-5">
        <input type="text" class="text-right form-control input-sm" name="offHireHfoPrice" ng-model="charterHireHDRBean.offHireHfoPrice"
         placeholder="0.00">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label"> Off Hire MGO Price </label>
       <div class="col-md-5">
        <input type="text" class="text-right form-control input-sm" name="offHireMgoPrice" ng-model="charterHireHDRBean.offHireMgoPrice"
         placeholder="0.00">
       </div>
      </div>
      <!-- <div class="form-group">
       <label class="col-md-4 control-label">Communication</label>
       <div class="col-md-5">
        <input type="text" class="text-left form-control input-sm" name="communication" ng-model="charterHireHDRBean.communication">
       </div>
      </div> -->
      
     </div>
     <div class="col-lg-6">
      <div class="form-group ">
       <label class="col-md-4 control-label"></label>
       <label class="control-label col-md-offset-1 "></label>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Vessel Owner
       </label>
       <div class="col-md-5 ">
        <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.owner" name="Owner" friendly-name="Owner"
         validation="required" readonly />
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Exchange Rate
       </label>
       <div class="col-md-5">
        <input type="text" class="text-right form-control input-sm" style="pointer-events: none;" name="exchangeRate"
         friendly-name="Exchange Rate" validation="required" ng-model="charterHireHDRBean.exchangeRate">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        On Hire Date
       </label>
       <div class="col-md-5">
        <ng-bs3-datepicker data-ng-model="charterHireHDRBean.onHireDate" name="onHireDate" friendly-name=" On Hire Date" validation="required" />
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        On Hire HFO Qty
       </label>
       <div class="col-md-5">
        <input type="text" class="text-right form-control input-sm" ng-model="charterHireHDRBean.onHireHfoQty" name="onHireHfoQty"
         friendly-name="On Hire HFO Qty" validation="required" placeholder="0.00">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        On Hire MGO Qty
       </label>
       <div class="col-md-5">
        <input type="text" class="text-right form-control input-sm" ng-model="charterHireHDRBean.onHireMgoQty" name="onHireMgoQty"
         friendly-name="On Hire MGO Qty" validation="required" placeholder="0.00">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        On Hire HFO Price
       </label>
       <div class="col-md-5">
        <input type="text" class="text-right form-control input-sm" ng-model="charterHireHDRBean.onHireHfoPrice" name="onHireHfoPrice"
         friendly-name="On Hire HFO Price" validation="required" placeholder="0.00">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        On Hire MGO Price
       </label>
       <div class="col-md-5">
        <input type="text" class="text-right form-control input-sm" ng-model="charterHireHDRBean.onHireMgoPrice" name="onHireMGoPrice"
         friendly-name="On HireMGO Price" validation="required" placeholder="0.00">
       </div>
      </div>
      <div class="form-group">
       <label class="col-md-4 control-label">
        Add Comm 2.5 %
       </label>
       <div class="col-md-4">
       <input type="text" class="form-control input-sm" ng-if="charterHireHDRBean.addComm=='YES'" value = "Yes">
       <input type="text" class="form-control input-sm" ng-if="charterHireHDRBean.addComm=='NO'" value = "No">
       </div>
       
      </div>
       <!--  <div id="charterTermsValidates">
       <div class="form-group">
        <label class="col-md-4 control-label">
         Charter From Date
        </label>
        <div class="col-md-5">
         <ng-bs3-datepicker data-ng-model="charterHireHDRBean.charterFromDate" name="charterFromDate" friendly-name="Charter From Date"
          validation="required" />
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Charter To Date
        </label>
        <div class="col-md-5">
         <ng-bs3-datepicker data-ng-model="charterHireHDRBean.charterToDate" name="charterToDate" friendly-name="Charter To Date"
          validation="required" />
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-4 control-label">
         Charter Liability
        </label>
        <div class="col-md-5">
         <input type="text" class="text-right form-control input-sm" ng-model="charterHireHDRBean.charterLiability" name="Charter Liability"
          friendly-name="Charter Liability" validation="required" placeholder="0.00">
        </div>
       </div>  
      </div> -->
     </div>
    </fieldset>
   </div>
  </div>
  <div>
   <table class="table table-striped b-t b-light">
    <thead>
     <tr style="background-color: #eee;">
      <th class="text-center padding-both-side-2" style="width: 250px;">From Date</th>
      <th class="text-center padding-both-side-2" style="width: 250px;">To Date</th>
      <th class="text-center padding-both-side-2">Charter Hire Amount</th>
      <th class="text-center padding-both-side-2">JV Charter Hire Amount</th>
      <th class="text-center padding-both-side-2">Cevll</th>
      <!-- <th class="text-center padding-both-side-2">Owners Expenses</th> -->
   <!--    <th class="text-center padding-both-side-2">CEV/LL</th> -->
     </tr>
    </thead>
    <tbody>
     <tr ng-repeat="chaterHireDTLBean in charterHireHDRBean.lChaterHireDTLBean| filter:filterDeletedDtl ">
      <td>
       <ng-bs3-datepicker data-ng-model="chaterHireDTLBean.fromDate" name="fromDate" friendly-name="From Date" disabled validation="required" />
      </td>
      <td class="padding-both-side-2">
       <ng-bs3-datepicker data-ng-model="chaterHireDTLBean.toDate" name="toDate" friendly-name="To Date" disabled validation="required" />
      </td>
      <td class="padding-both-side-2">
       <input type="text" class="text-right form-control input-sm" placeholder="0.00" ng-model="chaterHireDTLBean.charterHireAmount"
        name="charterHireAmount" friendly-name="Charter Hire Amount" validation="required" disabled>
      </td>
      <td class="padding-both-side-2">
       <input type="text" class="text-right form-control input-sm" placeholder="0.00" ng-model="chaterHireDTLBean.jvCharterHireAmount"
        name="jvCharterHireAmount" friendly-name="JV Charter Hire Amount" validation="required" disabled>
      </td>
        <td class="padding-both-side-2">
       <input type="text" class="text-right form-control input-sm" placeholder="0.00" ng-model="chaterHireDTLBean.cevll"
        name="cevll" friendly-name="cevll" validation="required" disabled>
      </td>
    <!--   <td class="padding-both-side-2">
       <input type="text" class="text-right form-control input-sm" placeholder="0.00" ng-model="chaterHireDTLBean.ownersExpenses"
        name="charterLiability" friendly-name="Charter Liability" validation="required" disabled>
      </td> -->
      <!-- <td class="padding-both-side-2">
       <input type="text" class="text-right form-control input-sm" placeholder="0.00" ng-model="chaterHireDTLBean.cevLL"
        name="charterLiability" friendly-name="Charter Liability" validation="required">
      </td> -->
     </tr>
    </tbody>
   </table>
  </div>
   <div class="row">
   <div class="col-lg-12">
   <!--<div class="form-group">
     <label class="col-md-4 control-label">
      Lashin
     </label>
     <div class="col-md-2">
      <input type="text" class="text-left form-control input-sm"  disabled name="lashin" ng-model="charterHireHDRBean.lashin">
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-4 control-label">
      Representation Or Victualling
     </label>
     <div class="col-md-2">
      <input type="text" class="text-left form-control input-sm" disabled name="repOrVictual" ng-model="charterHireHDRBean.repOrVictual">
     </div>
    </div> -->
    <div class="form-group">
     <label class="col-md-4 control-label">
      Bunker Remarks
     </label>
     <div class="col-md-5">
      <textarea rows="3" cols="43" class="form-control input-sm" name="bunkerRemarks" friendly-name="Bunker Details" validation="required"
       ng-model="charterHireHDRBean.bunkerRemarks" disabled></textarea>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-4 control-label">
      Owner Bank Details
     </label>
     <div class="col-md-5">
      <textarea rows="3" cols="43" class="form-control input-sm" name="OwnerBankDetails" friendly-name="Owner Bank Details" validation="required"
       ng-model="charterHireHDRBean.ownerBankDetails" disabled></textarea>
     </div>
    </div>
    <div class="form-group">
     <label class="col-md-4 control-label">
      General Remarks
     </label>
     <div class="col-md-5">
      <textarea rows="3" cols="43" class="form-control input-sm" name="GeneralRemarks" friendly-name="General Remarks" validation="required"
       ng-model="charterHireHDRBean.generalRemarks" disabled></textarea>
     </div>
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