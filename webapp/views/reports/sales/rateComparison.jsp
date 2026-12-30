<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" >
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>   
       <div class="form-group">
        <label class="col-md-5 control-label">Customer-1</label>
        <div class="col-md-6">        
  		<div class="input-group">
            <selectivity list="customerList" property="quotation.fromCust" id="fromCust_id" ng-model="quotation.fromCust"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('fromCust')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>         
        </div>
       </div>
       
        <div class="form-group">
        <label class="col-md-5 control-label">Valid From -1 </label>
        <div class="col-md-6 inputGroupContainer">
         <div class="input-group input-append date" id="validFromDate1">
          <input type="text" class="form-control input-sm" name="validFrom1" id="validFrom1" ng-model="quotation.validFrom1" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       
           <div class="form-group">
        <label class="col-md-5 control-label">Valid To -1 </label>
        <div class="col-md-6 inputGroupContainer">
         <div class="input-group input-append date" id="validToDate1">
          <input type="text" class="form-control input-sm" name="validTo1" id="validTo1" ng-model="quotation.validTo1" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       
       </fieldset>
     </div>
     
       <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>   
       <div class="form-group">
        <label class="col-md-5 control-label">Customer-2</label>
        <div class="col-md-6">        
  		<div class="input-group">
            <selectivity list="customerList" property="quotation.toCust" id="toCust_id" ng-model="quotation.toCust"></selectivity>
          <span class="input-group-btn ">
           <button class="btn btn-info input-sm" type="button" ng-click="clearData('toCust')" style="margin-top:-4px">
            <i class="fa fa-times"></i>
           </button>
          </span>
         </div>         
        </div>
       </div>
       
       <div class="form-group">
        <label class="col-md-5 control-label">Valid From -2 </label>
        <div class="col-md-6 inputGroupContainer">
         <div class="input-group input-append date" id="validFromDate2">
          <input type="text" class="form-control input-sm" name="validFrom2" id="validFrom2" ng-model="quotation.validFrom2" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       
           <div class="form-group">
        <label class="col-md-5 control-label">Valid To -2 </label>
        <div class="col-md-6 inputGroupContainer">
         <div class="input-group input-append date" id="validToDate2">
          <input type="text" class="form-control input-sm" name="validTo2" id="validTo2" ng-model="quotation.validTo2" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       
       </fieldset>
     </div>
   
     
    </div>
    <div class="row text-center">
     <div class="row">
      <div class="col-md-12 ">
       <security:authorize access="hasRole('${form_code}_${export}')">
        <button class="btn btn-success" type="button" tooltip="Search" ng-click="dateWiseCompare()">
         <i class="fa fa-export"></i> Dates Wise Comparison
        </button>
       </security:authorize>
         <security:authorize access="hasRole('${form_code}_${export}')">
        <button class="btn btn-warning" type="button" tooltip="Search" ng-click="customerWiseCompare()">
         <i class="fa fa-export"></i>  Customer Wise comparison
        </button>
       </security:authorize>
       
       
       
       
       <button class="btn btn-info" type="reset" tooltip="Reset" ng-click="resetData()">
        <i class="fa fa-undo"></i> Reset
       </button>
    
   <div class="excel"></div>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>

