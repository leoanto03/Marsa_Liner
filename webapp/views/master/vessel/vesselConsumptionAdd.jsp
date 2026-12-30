<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal"  name="VesselComsumptionForm" novalidate method="post">
    <div class="row" style="border: 0px solid Red">
	<div class=" col-lg-12" style="border: 0px solid Red">
	<div class="col-lg-4" style="border: 0px solid Red">
		
	<!--  label for  Vessel Name -->
      <div class="form-group" style="border: 0px solid Red"  ng-if="!isEdit">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Vessel </label> <span
										style="color: red;">*</span>
								</div>
								<div class="col-md-6 inputGroupContainer">
									<selectivity list="vesselList" id="vesselCode" name="Vessel"
										property="databank.vesselCode"
										ng-model="databank.vesselCode" validation="required"
										friendly-name="Vessel" form-name="VesselComsumptionForm"></selectivity>
								</div>
		</div>
							<div class="form-group" style="border: 0px solid Red"  ng-if="isEdit">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Vessel </label> <span
										style="color: red;">*</span>
								</div>
								<div class="col-md-6 inputGroupContainer">
									<selectivity list="vesselList" id="vesselCode" name="Vessel"
										property="databank.vesselCode"
										ng-model="databank.vesselCode" validation="required"
										friendly-name="Vessel" form-name="VesselComsumptionForm"  disabled="true" ></selectivity>
								</div>
							</div>
							
							</div>
	
	<!--  label for  Vessel min Speed -->	
	<div class="col-lg-4" style="border: 0px solid Red">		
      <div class="form-group" style="border: 0px solid Red"  ng-if="!isEdit">
			<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label">Minimum Speed</label> <span
										style="color: red;">*</span>
								</div>
					<div class="col-md-6 inputGroupContainer">
						<input type="text" class="form-control input-sm"
						id="minspeed" name="minspeed" ng-model="databank.minSPeed" 
						friendly-name="minspeed" form-name="VesselComsumptionForm" validation="required|numeric" ng-pattern-restrict="^[0-9\.]+$" maxlength="4"/>
					</div>
			</div>
			
		<div class="form-group" style="border: 0px solid Red"  ng-if="isEdit">
			<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label">Minimum Speed</label> <span
										style="color: red;">*</span>
								</div>
					<div class="col-md-6 inputGroupContainer">
						<input type="text" class="form-control input-sm"
						id="minspeede" name="minspeed" ng-model="databank.minSPeed" 
						friendly-name="minspeed" form-name="VesselComsumptionForm" validation="required|numeric" ng-pattern-restrict="^[0-9\.]+$" maxlength="4"/>
					</div>
			</div>
			</div>
	<!--  label for  Vessel Max Speed -->
	<div class="col-lg-4" style="border: 0px solid Red">	
     <div class="form-group" style="border: 0px solid Red"  ng-if="!isEdit">
					 	<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label">Maximum Speed</label> <span
										style="color: red;">*</span>
								</div>
							<div class="col-md-6 inputGroupContainer">
									
							<input type="text" class="form-control input-sm"
								id="maxspeed" name="maxspeed" ng-model="databank.maxSPeed" 
										friendly-name="maxspeed" form-name="VesselComsumptionForm" validation="required|numeric" ng-pattern-restrict="^[0-9\.]+$" maxlength="4"/>
								</div>
			</div>
			
			<div class="form-group" style="border: 0px solid Red"  ng-if="isEdit">
					 	<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label">Maximum Speed</label> <span
										style="color: red;">*</span>
								</div>
							<div class="col-md-6 inputGroupContainer">
									
							<input type="text" class="form-control input-sm"
								id="maxspeed" name="maxspeed" ng-model="databank.maxSPeed" 
										friendly-name="maxspeed" form-name="VesselComsumptionForm" validation="required|numeric" ng-pattern-restrict="^[0-9\.]+$" maxlength="4"/>
								</div>
			</div>
        
       </div>
       </div>
       </div>
       <br><br>
       
      
     <div class="table-responsive" style="border: 0px solid Red; min-height: 208px;">
      <table class="table table-striped b-t b-light">
        <thead>
          <tr>
            <th colspan=1 class="width_1">SELECT</th>
            <th colspan=1 class="width_10 text-center">Vessel Speed <span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center">Main Engine Comsumption <span style="color: red;">*</span></th>
            <th colspan=1 class="width_10 text-center">Auxiliary Comsumption (Per Day)<span style="color: red;">*</span></th>
          </tr>
        </thead>
        <tbody ng-repeat="(trIndex, row) in databank.vesselConsumptionDet">
        	<tr>
	            <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
	            		       
	          	<td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		<input type="text" class="form-control input-sm" data-ng-model="row.speed" 
							name="speed{{trIndex}}" 
							friendly-name="{{ 'Row' + $index + '(VLSFO 0.5%)'}}" validation="required|numeric" ng-pattern-restrict="^[0-9\.]+$" maxlength="5"/>
	            		</div>
	              	</div>
	            </td>
	            
	            <td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		<input type="text" class="form-control input-sm" data-ng-model="row.meCons" 
							name="meCons{{trIndex}}"  
							friendly-name="{{ 'Row' + $index + '(HSFO 380CST)'}}" validation="required|numeric" ng-pattern-restrict="^[0-9\.]+$" maxlength="5"/>
	            		</div>
	              	</div>
	            </td>
	            
	            <td class="width_10">
	          		<div class="row" >
	            		<div class="col-xs-12">
	            		<input type="text" class="form-control input-sm" data-ng-model="row.auxCons" 
							name="auxCons{{trIndex}}" 
							friendly-name="{{ 'Row' + $index + '(LSMGO 0.1%)'}}" validation="required|numeric" ng-pattern-restrict="^[0-9\.]+$" maxlength="5"/>
	            		</div>
	              	</div>
	            </td>	     	            	            	           	
     		</tr>    		
      	</tbody>
      </table>
      <div class="padding-right-5" id="AddOrRmvebtn">
           <button ng-click="addCredRow(databank.vesselConsumptionDet)" class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled="" type="button">
            <i class="fa fa-plus"></i>
           </button>
           <button ng-click="removeCredRow(databank.vesselConsumptionDet)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
            <i class="fa  fa-trash-o"></i>
           </button>
      </div> <!-- /padding-right-5 - /AddOrRmvebtn -->
	</div>
       
       
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button ng-model="add" class="btn btn-success" ng-if="!isEdit" type="button" class="btn btn-success"  ng-click="save(VesselComsumptionForm,databank)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button ng-model="add" class="btn btn-success" ng-if="isEdit" type="button" class="btn btn-success" ng-click="update(VesselComsumptionForm,databank)">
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
