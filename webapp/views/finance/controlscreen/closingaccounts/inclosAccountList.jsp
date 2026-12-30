<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form name="accountClosingForm" class="form-horizontal" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Voyage</label>
        <div class="col-md-7">
         <div id="voyage" class="selectivity-input example-input selectivity-slot vessel_sel"></div>
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
       <div class="form-group">
        <label class="col-md-12 control-label text-center">Accounting Week / Period Closing</label>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-6 col-lg-6">
      <div class="form-group">
       <label class="col-md-5 control-label">From Date</label>
       <div class="col-md-7 ">
        <div class="input-group input-append date" id="fromdateDP">
         <input type="text" class="form-control " name="fromdate" id="fromdate" ng-model="closeact.wkfromdate" friendly-name="From Date" placeholder='dd/mm/yyyy' />
         <span class="input-group-addon add-on">
          <span class="glyphicon glyphicon-calendar"></span>
         </span>
        </div>
       </div>
      </div>
     </div>
     <div class="col-sm-12 col-md-12 col-lg-6">
      <div class="form-group">
       <label class="col-md-5 control-label">To Date</label>
       <div class="col-md-7 ">
        <div class="input-group input-append date" id="toDateDp">
         <input type="text" class="form-control " name="todate" id="todate" ng-model="closeact.wktodate" friendly-name="To Date" placeholder='dd/mm/yyyy' />
         <span class="input-group-addon add-on">
          <span class="glyphicon glyphicon-calendar"></span>
         </span>
        </div>
       </div>
      </div>
     </div>
    </div>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
       <div class="form-group">
        <label class="col-md-12 control-label text-center">Financial year closing</label>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-6 col-lg-6">
      <div class="form-group">
       <label class="col-md-5 control-label">From Date</label>
       <div class="col-md-7 ">
        <div class="input-group input-append date" id="fromdatefDP">
         <input type="text" class="form-control " name="finfromdate" id="finfromdate" ng-model="closeact.finfromdate" friendly-name="From Date" placeholder='dd/mm/yyyy' />
         <span class="input-group-addon add-on">
          <span class="glyphicon glyphicon-calendar"></span>
         </span>
        </div>
       </div>
      </div>
     </div>
     <div class="col-sm-12 col-md-12 col-lg-6">
      <div class="form-group">
       <label class="col-md-5 control-label">To Date</label>
       <div class="col-md-7 ">
        <div class="input-group input-append date" id="toDatefDp">
         <input type="text" class="form-control " name="fintodate" id="fintodate" ng-model="closeact.fintodate" friendly-name="To Date" validation="required" placeholder='dd/mm/yyyy' />
         <span class="input-group-addon add-on">
          <span class="glyphicon glyphicon-calendar"></span>
         </span>
        </div>
       </div>
      </div>
     </div>
    </div>
    
     <div class="row">
          <fieldset>
           <div class="form-group">
            <label class="col-md-4 control-label">Account Head Type </label>
            <div class="controls col-md-4">
             <label class="radio-inline"><input id="redRadio" type="radio" ng-model="closeact.type" value="Income" ng-change="changeType(closeact,accountClosingForm)"/> Income</label>

   
   <label class="radio-inline"> <input id="greenRadio" type="radio" ng-model="closeact.type" value="Expenses" ng-change="changeType(closeact,accountClosingForm)"/>Expenses</label>

 
   <label class="radio-inline"> <input id="blueRadio" type="radio" ng-model="closeact.type" value="Asset" ng-change="changeType(closeact,accountClosingForm)"/>Assets</label>
    
   <label class="radio-inline"> <input id="blueRadio" type="radio" ng-model="closeact.type" value="Liabilities" ng-change="changeType(closeact,accountClosingForm)"/>Liabilities</label>
 
            </div>
           </div>
          </fieldset>
         </div>
         
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <div class="content">
       <div class="form-actions">
        <div class="row">
         <div class="col-md-12">
          <button class="btn btn-success" type="button" ng-click="save()">
           <i class="fa fa-save"></i>
           Save
          </button>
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