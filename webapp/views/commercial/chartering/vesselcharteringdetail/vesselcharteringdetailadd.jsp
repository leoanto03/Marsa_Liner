<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal"  name="Calenderfo" novalidate method="post">
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
        <div class="form-group">
        <label class="col-md-4 control-label">
       Vessel
         <span style="color: red;"> *</span>
        </label>  
			<div class="col-md-6 inputGroupContainer">
									<selectivity list="vesselList" id="vesselCode" name="Vessel"
										property="databank.vesselCode"
										ng-model="databank.vesselCode" validation="required"
										friendly-name="Vessel" form-name="Calenderfo"></selectivity>
								</div>

        </div>  
       <div class="table-responsive">
      <table class="table table-striped b-t b-light">
        <thead>
          <tr>
            <th colspan=1 class="width_1"></th>
            <th colspan=1 class="width_10 text-center"> From Date <span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center">To date <span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center">Charter Type <span style="color: red;">*</span></th>
         <!--    <th colspan=1 class="width_10 text-center">LSMGO 0.1% <span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center"> MGO 0.5% <span style="color: red;">*</span></th>  
      <!--             <th colspan=1 class="width_10 text-center" ng-if="databank.port=='AEFUJ' || databank.port=='PSA'" > MGO 0.5% <span style="color: red;">*</span></th>  -->
            <th colspan=1 class="width_10 text-center" ng-if="databank.port=='PSA'" >MOPS GO 10PPM</th> 
            <th colspan=1 class="width_10 text-center" ng-if="databank.port=='PSA'" >MOPS FO 0.5%<span style="color: red;">*</span></th>
           
          </tr>
        </thead>
        <br> 
        <br>
        <tbody ng-repeat="(trIndex, row) in databank.detailtab" ng-controller="datetimectrl">
        	<tr>
	            <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
	            		       
	          	<td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	         	  			<ng-bs3-datepicker data-ng-model="row.fromdate" date-format="DD/MM/YYYY " 
							form-name="Calenderfo" name="fromdate{{trIndex}}"  id="fromDate{{trIndex}}"  
        					 validation="required" friendly-name="{{ 'From Date' + $index + '(Date)'}}" 
        					 ng-blur="fromDateCalculation(row.fromdate,trIndex,row)" />													      					 
	         	  		</div>
	              	</div>
	            </td> 
	             
	              	<td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	         	  			<ng-bs3-datepicker data-ng-model="row.todate" date-format="DD/MM/YYYY " 
							form-name="Calenderfo" name="todate{{trIndex}}"  id="toDate{{trIndex}}"  
        					 validation="required"  friendly-name="{{ 'To date' + $index + '(Date)'}}"
        					 ng-blur="toDateCalculation(row.todate,trIndex,row)"
        					 />													      					 
	         	  		</div>

	              	</div>
	            </td>
	            <td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		<input type="text" class="form-control input-sm" data-ng-model="row.charterty" 
							name="lowcharterty{{trIndex}}" validation="required" 
							friendly-name="{{ 'charter type' + $index}}"/>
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
<!-- 							friendly-name="{{ 'Row' + $index + '(sulphurmgo)'}}"/> -->
<!-- 	            		</div> -->
<!-- 	              	</div> -->
<!-- 	              	</div> -->
<!-- 	            </td> -->
				
				             	            	           	
     		</tr>    		
      	</tbody>
      </table> 
      <br> 
      <br>
      <div class="padding-right-5" id="AddOrRmvebtn">
           <button ng-click="addCredRow(databank.detailtab)" class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled="" type="button">
            <i class="fa fa-plus"></i>
           </button>
           <button ng-click="removeCredRow(databank.detailtab)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
            <i class="fa  fa-trash-o"></i>
           </button>
      </div> <!-- /padding-right-5 - /AddOrRmvebtn -->
	</div>
       
       
       
	   
	   </fieldset>
     </div>
    </div>  
    
    <br>
    <br> 
    
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button ng-model="add" class="btn btn-success" ng-if="!isEdit" type="button" class="btn btn-success"  ng-click="save(Calenderfo)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button ng-model="add" class="btn btn-success" ng-if="isEdit" type="button" class="btn btn-success" ng-click="update(Calenderfo)">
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
