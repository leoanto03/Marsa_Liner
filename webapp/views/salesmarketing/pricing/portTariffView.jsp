<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
 <%@include file="/views/layout/panel-header-form.jsp"%>
<!--   <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a> Sales & Marketing </a>
    </li>
    <li>
     <a>Pricing</a>
    </li>
    <li>
     <a>Port Tariff</a>
    </li>
   </ol>
 -->  </div>
  <div class="panel-body">
   <form class="form-horizontal" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Port</label>
        <div class="col-md-7">
         <label class="col-md-12  text-left control-label">{{porttariff.port}}</label>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Valid From </label>
        <div class="col-md-7 inputGroupContainer">
         <label class="col-md-12 text-left control-label"> {{porttariff.validFrom}}</label>
        </div>
       </div>
        <div class="form-group">
        <label class="col-md-5 control-label">Valid To </label>
        <div class="col-md-7 inputGroupContainer">
         <label class="col-md-12 text-left control-label"> {{porttariff.validTo}}</label>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Calculate Service Tax</label>
        <div class="col-md-7 ">
         <label class="col-md-12 text-left  control-label"> {{porttariff.serviceTax}}</label>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Port Charge Type</label>
        <div class="col-md-7">
         <label class="col-md-12 text-left control-label"> {{porttariff.chargeType}}</label>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Display Order</label>
        <div class="col-md-7">
         <label class="col-md-12 text-left control-label"> {{porttariff.displayOrder}}</label>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Currency</label>
        <div class="col-md-6 inputGroupContainer">
         <label class="col-md-12 text-left control-label"> {{porttariff.currency}}</label>
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <br>
    <div class="row book-widget-row">
     <fieldset>
      <div ng-show="calcutetype == 'flat'">
       <div class="col-sm-12 col-md-12 col-lg-12">
        <table class="table table-striped b-t b-light table-hover dataTable no-footer">
         <tr>
          <th>Charge Unit</th>
          <th>Operation</th>
          <th>Value on</th>
          <th>Operation</th>
          <th>Value on</th>
         </tr>
         <tr ng-repeat="data in handsontable">
          <td>{{data.chargeunit}}</td>
          <td>{{data.operation1}}</td>
          <td>{{data.slabon1}}</td>
          <td>{{data.operation2}}</td>
          <td>{{data.slabon2}}</td>
         </tr>
        </table>
       </div>
      </div>
      <div ng-show="calcutetype == 'slab'">
       <div class="col-sm-12 col-md-12 col-lg-12">
        <table class="table table-striped b-t b-light table-hover dataTable no-footer">
         <tr>
          <th>Slab on</th>
          <th>From</th>
          <th>To</th>
          <th>Charge Unit</th>
          <th>Operation</th>
          <th>Value on</th>
          <th>Operation</th>
          <th>Value on</th>
         </tr>
         <tr ng-repeat="data in handsontable">
          <td>{{data.slabon1}}</td>
          <td>{{data.from}}</td>
          <td>{{data.to}}</td>
          <td>{{data.chargeunit}}</td>
          <td>{{data.operation}}</td>
          <td>{{data.slabon2}}</td>
          <td>{{data.operation2}}</td>
          <td>{{data.slabon3}}</td>
         </tr>
        </table>
       </div>
      </div>
      <br>
      <br>
      <div ng-show="calcutetype == 'increamental'">
       <div class="col-sm-12 col-md-12 col-lg-12 ">
        <table class="table table-striped b-t b-light table-hover dataTable no-footer">
         <tr>
          <th>Slab on</th>
          <th>From</th>
          <th>To</th>
          <th>Charge Unit</th>
          <th>Operation</th>
          <th>Value on</th>
         </tr>
         <tr ng-repeat="data in handsontable">
          <td>{{data.slabon1}}</td>
          <td>{{data.from}}</td>
          <td>{{data.to}}</td>
          <td>{{data.chargeunit}}</td>
          <td>{{data.operation1}}</td>
          <td>{{data.slabon2}}</td>
         </tr>
        </table>
       </div>
      </div>
     </fieldset>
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