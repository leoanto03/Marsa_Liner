<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
 		<%@include file="/views/layout/panel-header-form.jsp"%>
 
  <!-- <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    
    <li>
     <a>EDI</a>
    </li>
    <li>
     <a x-ui-sref="">Test</a>
    </li>
   </ol> -->
  </div>
  <div class="panel-body">
   <form class="form-horizontal" >
   <div class="row book-widget-row">
    <div class="col-sm-12 col-md-10 col-lg-10">
     <fieldset>
      <div class="form-group ">
       <label class="col-md-6 control-label">EDI</label>
       <div class="col-md-4">
        <div id="edi"></div>
       </div>
      </div>
     </fieldset>
    </div>
    <div class="col-sm-12 col-md-10 col-lg-10">
     <fieldset>
      <div class="form-group">
       <label class="col-md-6 control-label">Customer</label>
       <div class="col-md-4">
        <div id="mloMaster" class="selectivity-input example-input selectivity-slot   pol_sel ">
         <div class="selectivity-single-select">
          <input type="text" class="selectivity-single-select-input  " ng-model="pol">
          <div class="selectivity-single-result-container">
           <div class="selectivity-placeholder"></div>
          </div>
          <i class="fa fa-sort-desc selectivity-caret"></i>
         </div>
        </div>
       </div>
      </div>
     </fieldset>
    </div>
    
       <div class="col-sm-12 col-md-10 col-lg-10">
     <fieldset>
      <div class="form-group">
       <label class="col-md-6 control-label">Invoice</label>
         <div class="col-md-4"> <input type="text" ng-model="invoice" class="form-control"></div>
      </div>
     </fieldset>
    </div>
 
   <div class="" ng-repeat="table in tables">
    <div class="col-sm-12 col-md-10 col-lg-10">
     <fieldset>
      <div class="form-group">
       <label class="col-md-6 control-label">{{table.ediInputDes}}</label>
       <div class="col-md-4">
        <input type="text" ng-model="table.section" class="form-control">
       </div>
      </div>
     </fieldset>
    </div>
   </div>
    <div class="" id="output" style="display:none;">
    <div class="col-sm-12 col-md-10 col-lg-10">
     <fieldset>
      <div class="form-group">
       <label class="col-md-6 control-label">Output</label>
       <div class="col-md-4">
          <textarea id="ediformat" style="width: 600px;height: 217px;" class="form-control"></textarea>
       </div>
      </div>
     </fieldset>
    </div>
   </div>
     </div>
         <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <div class="content">
       <div class="form-actions">
        <div class="row">
         <div class="col-md-12">
         
          <button class="btn btn-info" type="button" data-ng-click="generate()">EDI</button>
          
          <button class="btn btn-success" type="button" data-ng-click="generateInput()">Generate Input</button>
         
          <button class="btn btn-danger" ng-click="cancel()" type="button">
           <i class="fa fa-close"></i>
           Cancel
          </button>
         </div>
        </div>
       </div>
      </div>
     </div>
    </div>
    
   
       
     </form>
  </div>
 </div>
</div>

      