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
        <selectivity list="polList"  data-ng-model="databank.port" property="databank.port"   form-name="TenderCalenderForm"
							 id="port"  name="port"  validation="required" friendly-name="port" ></selectivity>
											 
        </div>
       </div>
       
       
       <div class="table-responsive">
      <table class="table table-striped b-t b-light">
        <thead>
          <tr>
            <th colspan=1 class="width_1" style="background-color: #ffbc00 !important;"></th>
            <th colspan=1 class="width_10 text-center" style="background-color: #ffbc00 !important;">Date <span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center" style="background-color: #ffbc00 !important;">VLSFO 0.5% <span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center" style="background-color: #ffbc00 !important;">HSFO 380CST <span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center" style="background-color: #ffbc00 !important;">LSMGO 0.1% <span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center" style="background-color: #ffbc00 !important;"> MGO 0.5% <span style="color: red;">*</span></th> 
<!--             <th colspan=1 class="width_10 text-center" ng-if="databank.port=='AEFUJ' || databank.port=='PSA'" > MGO 0.5% <span style="color: red;">*</span></th>  -->
            <th colspan=1 class="width_10 text-center" ng-if="databank.port=='PSA'" style="background-color: #ffbc00 !important;">MOPS GO 10PPM</th> 
            <th colspan=1 class="width_10 text-center" ng-if="databank.port=='PSA'" style="background-color: #ffbc00 !important;">MOPS FO 0.5%<span style="color: red;">*</span></th> 
            <th colspan=1 class="width_10 text-center" ng-if="databank.port=='PSA'" style="background-color: #ffbc00 !important;">BIO FUEL<span style="color: red;">*</span></th> 
            <th colspan=1 class="width_10 text-center" ng-if="databank.port=='NLRTM'" style="background-color: #ffbc00 !important;">BIO FUEL UCOME<span style="color: red;">*</span></th> 
            <th colspan=1 class="width_10 text-center" ng-if="databank.port=='NLRTM'" style="background-color: #ffbc00 !important;">BIO FUEL FAME<span style="color: red;">*</span></th> 
           
          </tr>
        </thead>
        <tbody ng-repeat="(trIndex, row) in databank.debittables">
        	<tr>
	            <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
	            		       
	          	<td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	         	  			<ng-bs3-datepicker data-ng-model="row.date" date-format="DD/MM/YYYY " 
							form-name="TenderCalenderForm" name="Date{{trIndex}}"  id="Date{{trIndex}}"  
        					 validation="required" friendly-name="{{ 'Row ' + (trIndex+1) + ' (Date)'}}" />													      					 
	         	  		</div>
	              	</div>
	            </td>
	            
	            <td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		<input type="text" class="form-control input-sm" data-ng-model="row.lowsulphur" 
							name="lowsulphur{{trIndex}}" validation="required|pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type"
							friendly-name="{{ 'Row ' + (trIndex+1) + ' (VLSFO 0.5%)'}}"/>
	            		</div>
	              	</div>
	            </td>
	            
	            <td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		<input type="text" class="form-control input-sm" data-ng-model="row.highsulphur" 
							name="highsulphur{{trIndex}}" validation="required||pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type" 
							friendly-name="{{ 'Row ' + (trIndex+1) + ' (HSFO 380CST)'}}"/>
	            		</div>
	              	</div>
	            </td>
	            
	            <td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		<input type="text" class="form-control input-sm" data-ng-model="row.mgsulphur" 
							name="mgsulphur{{trIndex}}" validation="required||pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type" 
							friendly-name="{{ 'Row ' + (trIndex+1) + ' (LSMGO 0.1%)'}}"/>
	            		</div>
	              	</div>
	            </td>
				<td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		 <div> 
	            		<input type="text" class="form-control input-sm" data-ng-model="row.mgohighsulphur" 
							name="mgohighsulphur{{trIndex}}" validation="required||pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type" 
							friendly-name="{{ 'Row ' + (trIndex+1) + ' (MGO 0.5%)'}}"/>
	            		</div>
	              	</div>
	            </td>
				
<!-- 				<td class="width_10"  ng-if="databank.port=='PSA' || databank.port=='AEFUJ'"> -->
<!-- 	          		<div class="row" > -->
<!-- 	            		<div class="col-xs-12"> -->
<!-- 	            		class="control-label" -->
<!-- 	            		 <div   >  -->
<!-- 	            		<input type="text" class="form-control input-sm" data-ng-model="row.sulphurmgo"  -->
<!-- 							name="sulphurmgo{{trIndex}}" validation="required"  -->
<!-- 							friendly-name="{{ 'Row' + (trIndex+1) + ' (sulphurmgo)'}}"/> -->
<!-- 	            		</div> -->
<!-- 	              	</div> -->
<!-- 	              	</div> -->
<!-- 	            </td> -->
				
				 <td class="width_10"  ng-if="databank.port=='PSA'">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		 <div   > 
	            		<input type="text" class="form-control input-sm" data-ng-model="row.goppmsulphur" 
							name="goppmsulphur{{trIndex}}" validation="pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type" 
							friendly-name="{{ 'Row ' + (trIndex+1) + ' (MOPS GO 10PPM)'}}"/>
	            		</div>
	            		</div>
	              	</div>
	            </td>
				
				<td class="width_10"   ng-if="databank.port=='PSA'">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		 <div  > 
	            		<input type="text" class="form-control input-sm" data-ng-model="row.mopssulphur" 
							name="mopssulphur{{trIndex}}" validation="required||pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type" 
							friendly-name="{{ 'Row ' + (trIndex+1) + ' (MOPS FO 0.5%)'}}"/>
	            		</div>
	              	</div>
	              	</div>
	            </td>	    
				
				<td class="width_10"   ng-if="databank.port=='PSA'">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		 <div  > 
	            		<input type="text" class="form-control input-sm" data-ng-model="row.biofuel" 
							name="biofuel{{trIndex}}" validation="required||pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type" 
							friendly-name="{{ 'Row ' + (trIndex+1) + ' (BIO FUEL%)'}}"/>
	            		</div>
	              	</div>
	              	</div>
	            </td>	
				
				<td class="width_10"   ng-if="databank.port=='NLRTM'">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		 <div  > 
	            		<input type="text" class="form-control input-sm" data-ng-model="row.biofuelUcome" 
							name="biofuelUcome{{trIndex}}" validation="required||pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type" 
							friendly-name="{{ 'Row ' + (trIndex+1) + ' (BIO FUEL UCOME)'}}"/>
	            		</div>
	              	</div>
	              	</div>
	            </td>	
				
				<td class="width_10"   ng-if="databank.port=='NLRTM'">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		 <div  > 
	            		<input type="text" class="form-control input-sm" data-ng-model="row.biofuelFame" 
							name="biofuelFame{{trIndex}}" validation="required||pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type" 
							friendly-name="{{ 'Row ' + (trIndex+1) + ' (BIO FUEL FAME)'}}"/>
	            		</div>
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
       <button ng-model="add" class="btn btn-success" ng-if="!isEdit" type="button" class="btn btn-success"  ng-click="save(TenderCalenderForm,tenderCalendar)">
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
