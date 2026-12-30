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
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Finance</a>
    </li>
    <li>
     <a>Control Screen</a>
    </li>
    <li>
     <a x-ui-sref="app.finance.controlscreen.currency">Currency Master</a>
    </li>
    <li>
     <a x-ui-sref="app.finance.currency.currencyView">View</a>
    </li>
   </ol>
  </div>
  <div class="panel panel-default">
   <div class="panel-body">
    <form class="form-horizontal" name="currencyAddForm" role="form" novalidate>
     <div class="row">
      <div class="col-sm-12 col-md-12 col-lg-9 col-lg-offset-1">
       <fieldset ng-disabled="viewDisable">
        <div class="form-group">
         <label class="col-md-3 control-label"> Currency Code </label>
         <div class="col-md-3">
          <input type="text" class="text-left form-control input-sm" name="currencyCode" data-ng-model="currencyData.currencyCode" name="currencyCode"
           id="currencyCode" object="currencyCode" validation="required" friendly-name="Currency Code">
         </div>
         <label class="col-md-3 control-label"> Currency Name </label>
         <div class="col-md-3">
          <input type="text" class="text-left form-control input-sm" name="currencyName" data-ng-model="currencyData.currencyName" name="currencyName"
           data-ng-model="currencyData.currencyName" name="currencyName" id="currencyCode" object="currencyName" validation="required"
           friendly-name="Currency Name">
         </div>
        </div>
        <div class="form-group">
         <label class="col-md-3 control-label"> Currency Rate To Base Currency </label>
         <label class="col-md-1 control-label"> From </label>
         <label class="col-md-0 control-label"> </label>
         <div class="col-md-2">
          <input type="text" class="text-left form-control input-sm" name="fromc" data-ng-model="currencyData.fromc" name="fromc" id="fromc" object="fromc"
           validation="required" friendly-name="Base Currency From">
         </div>
         <label class="col-md-3 control-label"> To </label>
         <div class="col-md-3">
          <input type="text" class="text-left form-control input-sm" name="toc" data-ng-model="currencyData.toc" name="toc" id="toc" object="toc"
           validation="required" friendly-name="Base Currency To">
         </div>
        </div>
        <div class="form-group">
         <label class="col-md-3 control-label"> Default Value </label>
         <label class="col-md-0 control-label"> </label>
         <div class="col-md-3">
          <input type="text" class="text-right form-control input-sm" placeholder="0.0000" name="currencyDefault" ng-model="currencyData.currencyDefault"
           name="currencyDefault" id="currencyDefault" object="currencyDefault" validation="required" friendly-name="Default Value" style="text-align: left">
         </div>
         <label class="col-md-3 control-label"> Fraction Part </label>
         <div class="col-md-3">
          <input type="text" class="text-right form-control input-sm" placeholder="0" name="currencyFraction" ng-model="currencyData.currencyFraction"
           name="currencyFraction" id="currencyDefault" object="currencyFraction" validation="required" friendly-name="Fraction Part " style="text-align: left">
         </div>
        </div>
        <div class="form-group">
         <label class="col-md-3 control-label"> Active </label>
         <div class="col-md-3">
          <input type="text" class="form-control input-sm" ng-if="currencyData.isActive=='Y'" value="Yes" />
          <input type="text" class="form-control input-sm" ng-if="currencyData.isActive=='N'" value="No" />
         </div>
         <label class="col-md-3 control-label"> Book Currency </label>
         <div class="col-md-3">
          <input type="text" class="form-control input-sm" ng-if="currencyData.bookCurrency=='Y'" value="Yes" />
          <input type="text" class="form-control input-sm" ng-if="currencyData.bookCurrency=='N'" value="No" />
         </div>
        </div>
       </fieldset>
      </div>
     </div>
     <div class="form-actions">
      <div class="row">
       <div class="col-md-12">
        <button class="btn btn-danger" ng-click="cancel()" type="button">
         <i class="fa fa-close"></i>
         Cancel
        </button>
       </div>
      </div>
     </div>
    </form>
   </div>
  </div>
 </div>
</div>
