<div class="wrapper-md">
 <!--   <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">-->
 <div class="panel panel-default panel-default-form" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <!--  div divide-->
   <div class="row" style="border: 0px solid Red">
    <div class=" col-lg-12" style="border: 0px solid Red">
     <!--  First column -->
     <div class="col-lg-4" style="border: 0px solid green">
      <!-- P.O Number -->
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5" style="border: 0px solid Red; text-align: right">
        <label class="control-label bold" style="border: 0px solid Red; text-align: right"> Journal Ref No.
       
        </label>
       </div>
       <div style="float: left; margin-top: 1px;">{{cashToMaster.journalRefNo}}</div>
      </div>
      <!--Vessel -->
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5" style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold" style="border: 0px solid Red; text-align: right"> Period </label>
       </div>
       <div style="float: left; margin-top: 0px;">{{cashToMaster.period}}</div>
      </div>
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5" style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold" style="border: 0px solid Red; text-align: right"> Item </label>
       </div>
       <div style="float: left; margin-top: 1px;">{{cashToMaster.item}}</div>
      </div>
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5" style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold" style="border: 0px solid Red; text-align: right;"> Local Amount </label>
       </div>
       <div style="float: left; margin-top: 1px;">{{cashToMaster.localAmount}}</div>
      </div>
     </div>
     <!--  2nd column -->
     <div class="col-lg-4" style="border: 0px solid green">
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5" style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold" style="border: 0px solid Red; text-align: right"> Date </label>
       </div>
       
        <div class="col-md-6" >
       		<div class="input-group input-append date" id="asOfDatediv">
	         	<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy" ng-model="cashToMaster.asOfDate" name="Date" id="asOfDate"
	          	validation="required" friendly-name="Date"> <span class="input-group-addon add-on"> <span class="glyphicon glyphicon-calendar"></span>
	         	</span>
        	</div>
       </div>
       
       <!-- <div style="float: left; margin-top: 1px;">{{cashToMaster.asOfDate}}</div> -->
      </div>
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5" style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold" style="border: 0px solid Red; text-align: right"> Year </label>
       </div>
       <div style="float: left; margin-top: 1px;">{{cashToMaster.year}}</div>
      </div>
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5" style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold" style="border: 0px solid Red; text-align: right"> Currency </label>
       </div>
       <div style="float: left; margin-top: 1px;">{{cashToMaster.currency}}</div>
      </div>
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5" style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold" style="border: 0px solid Red; text-align: right;"> USD Amount </label>
       </div>
       <div style="float: left; margin-top: 1px;">{{cashToMaster.usdAmount}}</div>
      </div>
     </div>
     <!--  3rd column -->
     <div class="col-lg-4" style="border: 0px solid green">
      <!-- Your Reference-->
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5" style="border: 0px solid Red; text-align: right">
        <label class="control-label bold" style="border: 0px solid Red; text-align: right"> Vessel </label>
       </div>
       <div style="float: left; margin-top: 1px;">{{cashToMaster.vesselName}}</div>
      </div>
      <!-- Designation -->
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5" style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold" style="border: 0px solid Red; text-align: right;"> Port </label>
       </div>
       <div style="float: left; margin-top: 1px;">{{cashToMaster.port}}</div>
      </div>
      
      <div class="form-group" style="border: 0px solid Red">
       <div class="col-md-5" style="border: 0px solid Red; text-align: right; clear: both">
        <label class="control-label bold" style="border: 0px solid Red; text-align: right"> Exchange Rate </label>
       </div>
       <div style="float: left; margin-top: 1px;">{{cashToMaster.exchangeRate}}</div>
      </div>
      
      
     </div>
    </div>
   </div>
   
   <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12">
     <div class="content">
      <div class="form-actions">
       <div class="row">
        <div class="col-md-12">
         <security:authorize access="hasRole('${form_code}_${approve}')">
          <button class="btn btn-success" ng-click="approveCashToMaster()" type="button" ng-if="operation=='approve'">
           <i class="fa fa-save"></i> Approve </button>
         </security:authorize>
         <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="cancel()">
          <i class="fa fa-close"></i> Cancel
         </button>
        </div>
       </div>
      </div>
      <!-- /form-actions -->
     </div>
    </div>
   </div>
  </div>
 </div>