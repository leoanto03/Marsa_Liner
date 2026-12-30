<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.custom-color-1 .panel-default-form .panel-heading {
    background-color: #d96825 !important;
    color: #263548;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal"  name="TenderCalenderForm" novalidate method="post">
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
        <div class="form-group">
        <label class="col-md-4 control-label">
       Port
         <span style="color: red;"> *</span>
        </label>
        <div class="col-md-4"> 
        <selectivity  list="polList"  data-ng-model="databank.port" property="databank.port"   form-name="TenderCalenderForm"
							 id="port"  name="port"  validation="required" friendly-name="port" ></selectivity>
											 
        </div>
       </div>
       
       
       <div class="table-responsive">
      <table class="table table-striped b-t b-light">
        <thead>
          <tr>
            <th colspan=1 class="width_1" style="background-color: #ffbc00 !important;"></th>
            <th colspan=1 class="width_10 text-center" style="background-color: #ffbc00 !important;">From Date<span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center" style="background-color: #ffbc00 !important;">To Date<span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center" style="background-color: #ffbc00 !important;">Term Deal AEJE1 Value<span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center" style="background-color: #ffbc00 !important;">Term Deal AEJE2 Value<span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center" style="background-color: #ffbc00 !important;">Term Deal Nhava Sheva Value<span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center" style="background-color: #ffbc00 !important;">Cochin duty paid<span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center" style="background-color: #ffbc00 !important;">Mangalore duty paid<span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center" style="background-color: #ffbc00 !important;">Cochin/Mangalore duty paid %<span style="color: red;">*</span></th>            
          </tr>
        </thead>
        <tbody ng-repeat="(trIndex, row) in databank.debittables">
        	<tr>	        
	            <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
	            		      		       
	          	<td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	         	  			<ng-bs3-datepicker data-ng-model="row.fromdate" date-format="DD/MM/YYYY " 
							form-name="TenderCalenderForm" name="Date{{trIndex}}"  id="fromdate{{trIndex}}"  
        					 validation="required" friendly-name="{{ 'Row' + ($index+1) + ' (From Date) '}}" />													      					 
	         	  		</div>
	              	</div>
	            </td>	            		       
	          	<td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	         	  			<ng-bs3-datepicker data-ng-model="row.toDate" date-format="DD/MM/YYYY " 
							form-name="TenderCalenderForm" name="To Date{{trIndex}}"  id="toDate{{trIndex}}"  
        					 validation="required" friendly-name="{{ 'Row' + ($index+1) + ' (To Date) '}}" />													      					 
	         	  		</div>
	              	</div>
	            </td>
	            
	            <td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		<input type="text" class="form-control input-sm" data-ng-model="row.termDealT1" 
							name="termDealT1{{trIndex}}" validation="required|pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type"
							friendly-name="{{ 'Row' + ($index+1) + ' (Term Deal AEJE1 Value) '}}"/>
	            		</div>
	              	</div>
	            </td>
	            
	            <td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		<input type="text" class="form-control input-sm" data-ng-model="row.termDealT2" 
							name="termDealT2{{trIndex}}" validation="required||pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type" 
							friendly-name="{{ 'Row' + ($index+1) + ' (Term Deal AEJE2 Value) '}}"/>
	            		</div>
	              	</div>
	            </td>
	            
	            <td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		<input type="text" class="form-control input-sm" data-ng-model="row.termDealJeddah" 
							name="termDealJeddah{{trIndex}}" validation="required||pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type" 
							friendly-name="{{ 'Row' + ($index+1) + ' (Term Deal JEDDAH Value) '}}"/>
	            		</div>
	              	</div>
	            </td>
	            
	            <td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		<input type="text" class="form-control input-sm" data-ng-model="row.cochinDutyPaidValue" 
							name="cochinDutyPaidValue{{trIndex}}" validation="required||pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type" 
							friendly-name="{{ 'Row' + ($index+1) + ' (Cochin Duty Paid) '}}"/>
	            		</div>
	              	</div>
	            </td>
	            
	            <td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		<input type="text" class="form-control input-sm" data-ng-model="row.vizagDutyPaidValue" 
							name="vizagDutyPaidValue{{trIndex}}" validation="required||pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type" 
							friendly-name="{{ 'Row' + ($index+1) + ' (Vizag Duty Paid) '}}"/>
	            		</div>
	              	</div>
	            </td>
	            
				<td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		 <div> 
	            		<input type="text" class="form-control input-sm" data-ng-model="row.cochinDutyPaidPerc" 
							name="cochinDutyPaidPerc{{trIndex}}" validation="required||pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type" 
							friendly-name="{{ 'Row' + ($index+1) + ' (Cochin Duty Paid%) '}}"/>
	            		</div>
	              	</div>
	            </td>     	            	            	           	
     		</tr>    		
      	</tbody>
      </table>
      <div class="padding-right-5" id="AddOrRmvebtn">
           <button ng-click="addCredRow(databank.debittables)" class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled="" type="button">
            <i class="fa fa-plus"></i>
           </button>
           <button ng-click="removeCredRow(databank.debittables)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
            <i class="fa  fa-trash-o"></i>
           </button>
      </div> <!-- /padding-right-5 - /AddOrRmvebtn -->
	</div>
       
       
       
	   
	   </fieldset>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button ng-model="add" class="btn btn-success" ng-if="!isEdit" type="button" class="btn btn-success"  ng-click="saveSpclPort(TenderCalenderForm,tenderCalendar)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button ng-model="add" class="btn btn-success" ng-if="isEdit" type="button" class="btn btn-success" ng-click="update(TenderCalenderForm,tenderCalendar)">
        <i class="fa fa-save"></i>
        Update
       </button>
       <button class="btn btn-info" type="button"  ng-click="reset()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       
       <button class="btn btn-danger" type="reset" class="btn btn-success"  ng-click="cancel()">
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
