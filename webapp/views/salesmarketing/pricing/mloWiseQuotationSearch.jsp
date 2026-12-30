<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
   <form name="mlowiseForm" class="form-horizontal" novalidate>
   
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
      <div class="form-group">
        <label class="col-md-4 control-label">CUSTOMER</label>
        <div class="col-md-5">
      
         <selectivity list="mlomaster" property="mlowiseQuot.mlo" id="mlo_id" 
          id="mlo_id" ng-model="mlowiseQuot.mlo" name="mlo_id"  validation="required" 
          friendly-name="CUSTOMER" form-name="mlowiseForm"></selectivity>
         
        
         
        </div>
       </div>
      </fieldset>
     </div>
    
         <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">VALID TO</label>
        <div class="col-md-5">
           <div class="input-group input-append date" id="validToDate">
          <input type="text" class="form-control input-sm" name="validTo" id="validTo" ng-model="mlowiseQuot.validTo" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
         
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">POL</label>
        <div class="col-md-5">
             <selectivity list="port" property="mlowiseQuot.pol" id="pol_id" ></selectivity>
        
        </div>
       </div>
      </fieldset>
     </div>
       <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">POD</label>
        <div class="col-md-5">
            <selectivity list="port" property="mlowiseQuot.pod" id="pod_id"></selectivity>
        
         
        </div>
       </div>
      </fieldset>
     </div>
      
    </div>
    
  <div class="form-actions">
     <div class="row">
      <div class="col-md-12 ">
            <div class="col-md-1 ">
      
      
			<span class ="padding-left-10">
		 		<a class="btn btn-success btn-sm" data-ng-click="helpVideo('MLO_Wise_Quotation','MLO Wise Quotation Help')"> Help video </a>	         	
		    </span>
		   
	    </div>
       <security:authorize access="hasRole('${form_code}_${search}')">
       <button class="btn btn-success" type="button" tooltip="Search" ng-click="onSearch(mlowiseForm)">
        <i class="fa fa-search"></i>
       Quot Search
       </button>
       
           <button class="btn btn-success" type="button" tooltip="Search" ng-click="onTransSearch(mlowiseForm)">
        <i class="fa fa-search"></i>
        T/S Quot Search
       </button>
       
      </security:authorize>
       <button type="reset" class="btn btn-info" tooltip="Reset">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       
       
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>

