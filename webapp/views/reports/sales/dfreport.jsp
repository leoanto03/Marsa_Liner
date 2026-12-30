<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" >
    <div class="row book-widget-row">
    
    <div class="col-md-4">
    <fieldset>
    <div class="form-group">
        <label class="col-md-5 control-label">Voyage <span style="color:red;">*</span></label>
        <div class="col-md-6">
        
       
       	<selectivity list="voyageList"
										property="quotation.voyage" id="voyage_id"
										name="voyage_id" ng-model="quotation.voyage"></selectivity>  
          
        </div>
       </div>
       </fieldset>
       </div>
            
        <div class="col-md-4" > <!-- ng-hide="quotation.slotid" -->
    <fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Customer </span></label>
								<div class="col-md-6 "
									class="selectivity-input example-input selectivity-slot voyage_sel">
									<select id="customerid" multiple="multiple" name="customerid"
										ng-model="quotation.customerid"
										ng-options="option.text for option in customerList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in customerList"
											value="{{getOptionId(option)}}"
											data-ng-bind-template="{{option.customerid}}"></option>
									</select>
								</div>
							</div>
						</fieldset>
       </div>
       
        <div class="col-md-4" > <!-- ng-hide="quotation.customerid" -->
    <fieldset>
    <div class="form-group">
        <label class="col-md-5 control-label">Slot </label>
        <div class="col-md-6">

       	<selectivity list="slotList"  property="quotation.slotid" id="slotid" name="slotid" ng-model="quotation.slotid"></selectivity>  
   
        </div>
       </div>
       </fieldset>
       </div>
       
  
       
       
        
  
    </div>
    <div class="row text-center">
     <div class="row">
      <div class="col-md-12 ">

       
        <div class="form-group">       
       
       <button class="btn btn-info" type="BUTTON" tooltip="Export" ng-click="excelExport()">
        <i class="fa fa-export"></i> Excel Export</button>
       
        <button class="btn btn-primary" type="BUTTON" tooltip="Reset" ng-click="reset()">
        <i class="fa fa-refresh"></i> Reset</button>
       
       
       </div>
    
   <div class="excel"></div>
      </div>
     </div>
   
   </form>
  </div>
 </div>
</div>

