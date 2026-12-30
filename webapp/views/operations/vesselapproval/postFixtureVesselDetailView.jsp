<style>
table.dataTable thead .sorting:after {
	content: "";
}

select {
	-webkit-appearance: none;
	padding: 0;
	text-indent: 8px;
	padding: 0 !important;
}

.input-group-addon {
	display: none !important;
}

.form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control
	{
	background-color: white !important;
	border: 0px !important;
}

.b-grey {
	border: 0px !important;
}
</style>

<div class="panel-body" style="background-color: white;">
 <form novalidate name="vesselDetailForm" method="POST" class="form-horizontal">
  <div class="row book-widget-row panel-default-form">
   <div class="col-sm-12 col-md-4 col-lg-4">
    <fieldset  ng-disabled="view">
     <div class="form-group">
      <label class="col-md-6 control-label">
       Vessel Name
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.vesselName" name="vessel Name" friendly-name="Vessel Name"
        validation="required" readonly style="border-color:white"/>
      </div>
     </div>
    </fieldset>
   </div>
  <!--  <div class="col-sm-12 col-md-4 col-lg-4">
    <fieldset>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Vessel Code
      </label>
      <label class="col-md-1 control-label" ng-if="vesselMasterBean.isEdit">{{vesselMasterBean.vesselCode}}</label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.vesselCode" name="Vessel Code" friendly-name="Vessel Code"
        validation="required" ng-readonly="statusA" />
      </div>
     </div>
    </fieldset>
   </div> -->
   <div class="col-sm-12 col-md-4 col-lg-4">
    <fieldset></fieldset>
   </div>
  </div>
  <div class="row book-widget-row">
   <div class="col-sm-12 col-md-4 col-lg-4">
    <fieldset  ng-disabled="view">
     <div class="form-group">
      <div class="col-md-12 text-center">
       <h4>COMMERCIAL</h4>
      </div>
     </div>
    </fieldset>
   </div>
  <!--  <div class="col-sm-12 col-md-4 col-lg-4">
    <fieldset>
     <div class="form-group">
      <div class="col-md-12 text-center">
       <h4>FEEDER</h4>
      </div>
     </div>
    </fieldset>
   </div> -->
   <div class="col-sm-12 col-md-4 col-lg-4">
    <fieldset></fieldset>
   </div>
  </div>
  <div class="row book-widget-row">
   <div class="col-sm-12 col-md-4 col-lg-4">
    <fieldset ng-disabled="view">
     <!-- <div class="form-group">
      <label class="col-md-6 control-label">
       Third Party
      </label>
      <div class="col-md-6">
       <div class="checkbox">
        <label class="i-checks">
         <input type="checkbox" class="checkbox style-0" name="isThirdParty" ng-model="vesselMasterBean.thirdParty" ng-readonly="statusA">
         <i></i>
        </label>
       </div>
      </div>
     </div> -->
     <div class="form-group">
      <label class="col-md-6 control-label"> Owner </label>
      <div class="col-md-6 inputGroupContainer">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.ownerShortName" name="Owner" friendly-name="Owner"
        validation="required" ng-readonly="statusA" />
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       DWT
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.dwt" name="DWT" friendly-name="DWT" validation="required"
        ng-readonly="statusA" />
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       GRT / NRT
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.grtNrt" name="grtNrt" friendly-name="GRT/NRT"
        validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       LOA / LBP (M)
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.loaLbpM" name="loaLBP" friendly-name="LOA / LBP (M)"
        validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Breadth
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.breadth" name="breadth" friendly-name="Breadth"
        validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Summer DWT / Draft
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.summerDwtDraft" name="summerDwtDraft"
        friendly-name="Summer DWT / Draft" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Registry
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.registry" name="registry" friendly-name="Registry"
        validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Class
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.cls" name="class" friendly-name="Class"
        validation="required" ng-readonly="statusA" />
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       IMO Number
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.imoNumber" name="imoNumber" friendly-name="IMO Number"
        validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Built
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.built" name="built" friendly-name="Built"
        validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Nominal Teus
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.nominalTeus" name="Nominal Teus"
        friendly-name="Nominal Teus" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Effective Teus @ 14 tons
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.effectiveTeus" name="effectiveTeus"
        friendly-name="Effective Teus" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Reefer Capacity
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.reeferCapacity" name="reeferCapacity"
        friendly-name="Reefer Capacity" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       SATC NO
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.satcNo" name="satcNo" friendly-name="SATC No"
        validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Call Sign
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="callSign" friendly-name="Call Sign" ng-model="vesselMasterBean.callSign"
        validation="required" ng-readonly="statusA">
      </div>
     </div>
    </fieldset>
   </div>
   <div class="col-sm-12 col-md-4 col-lg-4">
    <fieldset ng-disabled="view">
     <div class="form-group">
      <label class="col-md-6 control-label">
       Geared/Non Geared
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" ng-if="vesselMasterBean.gearedString=='Y'" value = "Geared">
       <input type="text" class="form-control input-sm" ng-if="vesselMasterBean.gearedString=='N'" value = "Non Geared">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Crane Capacity
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="craneCapacity" friendly-name="Crane Capacity"
        ng-model="vesselMasterBean.craneCapacity" placeholder="0" validation="required" ng-readonly="statusA">
      </div>
     </div>
   <div class="form-group">
      <label class="col-md-6 control-label">
      Fuel Oil Type	
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="foType" friendly-name="Fo Type" ng-model="vesselMasterBean.bunkerDescription"
        validation="required" ng-readonly="statusA">
      </div>
     </div>  

							<div class="form-group">
								<label class="col-md-6 control-label"> Fuel Oil CST </label>
								<div class="col-md-6 ">
									<select class="form-control"
										ng-model="vesselMasterBean.fuelOilCst"
										ng-options="fuelOilCst.id as fuelOilCst.text for fuelOilCst in fuelOilCstList">
										<option value=""></option>
									</select>

								</div>
							</div>   
     <div class="form-group">
      <label class="col-md-6 control-label">
       No of Crew
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="noOfCrew" friendly-name="No of Crew" ng-model="vesselMasterBean.noOfCrew"
        placeholder="0" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Flag / Official Number
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="flagOfficialNumber" friendly-name="Flag / Official Number"
        ng-model="vesselMasterBean.flagOfficialNumber" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Fresh Water Capacity
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="freshWaterCapacity" friendly-name="Fresh Water Capacity"
        ng-model="vesselMasterBean.freshWaterCapacity" placeholder="0.00" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       FO ME Cons @ 12 kts
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="FOMECons12kts" ng-model="vesselMasterBean.fomeCons12Kts"
        friendly-name="FO ME Cons @ 12 kts" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       FO ME Cons @ 13 kts
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="FOMECons13kts" friendly-name="FO ME Cons @ 13 kts"
        ng-model="vesselMasterBean.fomeCons13Kts" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       FO ME Cons @ 14 kts
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="FOMECons14kts" friendly-name="FO ME Cons @ 14 kts"
        ng-model="vesselMasterBean.fomeCons14Kts" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       FO ME Cons @ 15 kts
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="FOMECons15kts" friendly-name="FO ME Cons @ 15 kts"
        ng-model="vesselMasterBean.fomeCons15Kts" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       FO ME Cons @ 16 kts
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="FOMECons16kts" friendly-name="FO ME Cons @ 16 kts"
        ng-model="vesselMasterBean.fomeCons16Kts" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       FO ME Cons @ 17 kts
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="FOMECons17kts" friendly-name="FO ME Cons @ 17 kts"
        ng-model="vesselMasterBean.fomeCons17Kts" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Per Aux Cons @ Sea
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="perAuxConsSea" friendly-name="Per Aux Cons @ Sea"
        ng-model="vesselMasterBean.perAuxConsSea" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       MGO Cons @ Sea
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="mgoConsSea" friendly-name="MGO Cons @ Sea"
        ng-model="vesselMasterBean.mgoConsSea" validation="required" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Port Cons Idling
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="portConsIdling" friendly-name="Port Cons Idling"
        ng-model="vesselMasterBean.portConsIdling" validation="required" ng-readonly="statusA">
      </div>
     </div>
    </fieldset>
   </div>
   <div class="col-sm-12 col-md-4 col-lg-4">
    <fieldset ng-disabled="view">
     <div class="form-group">
      <label class="col-md-6 control-label">
       Port Cons With Cranes
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="portConsumptionWithCranes" friendly-name="Port Cons With Cranes"
        ng-model="vesselMasterBean.portConsWithCranes" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Port Cons Without Cranes
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="portConsumptionWithOutCranes" friendly-name="Port Cons Without Cranes"
        ng-model="vesselMasterBean.portConsWithoutCranes" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       MGO Cons @ Port
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="mgoConsPort" friendly-name="MGO Cons @ Port"
        ng-model="vesselMasterBean.mgoConsPort" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Per Reefer Cons @ Sea
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="perReeferConsSea" friendly-name=" Per Reefer Cons @ Sea"
        ng-model="vesselMasterBean.perReeferConsSea" ng-readonly="statusA">
      </div>
     </div>
     <div class="form-group">
      <label class="col-md-6 control-label">
       Per Reefer Cons @ Port
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="perReeferConsPort" friendly-name="Per Reefer Cons @ Port"
        ng-model="vesselMasterBean.perReeferConsPort" ng-readonly="statusA">
      </div>
     </div>
     <!-- <div class="form-group">
      <label class="col-md-6 control-label">
       Vessel Speed
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="vesselSpeed" friendly-name="Vessel Speed"
        ng-model="vesselMasterBean.vesselSpeed" placeholder="0.00" validation="required" ng-readonly="statusA" />
      </div>
     </div> -->
     <div class="form-group">
      <label class="col-md-6 control-label">
       High Cube Load
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="highCubeLoad" friendly-name="High Cube Load"
        ng-model="vesselMasterBean.highCubeLoad" ng-readonly="statusA" />
      </div>
     </div>
     <!-- <div class="form-group">
      <label class="col-md-6 control-label">
       SWL of Capacity
      
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name=" SWLofCapacity" friendly-name="SWL of Capacity"
        ng-model="vesselMasterBean.swlOfCapacity" placeholder="0" ng-readonly="statusA" />
      </div>
     </div> -->
     <div class="form-group">
      <label class="col-md-6 control-label">
       No Of Cranes
      
      </label>
      <div class="col-md-6">
       <input type="text" validation="integer|required" class="form-control input-sm" name="noOfCranes" friendly-name="No Of Cranes"
        ng-model="vesselMasterBean.noOfCranes" placeholder="0" ng-readonly="statusA" />
      </div>
     </div>
      <div class="form-group">
      <label class="col-md-6 control-label">
       Mobile Number
      </label>
      <div class="col-md-6">
       <input type="text" validation="integer|required" class="form-control input-sm" name="mobNo" friendly-name="Mobile Number"
        ng-model="vesselMasterBean.mobNo"  ng-readonly="statusA" />
      </div>
     </div>
    </fieldset>
   </div>
  </div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
    <button class="btn btn-danger" ng-click="redirectToState('app.operations.charterhirestatement.list')" type="button">
      <i class="fa fa-close"></i>
      Cancel
     </button> 
    </div>
   </div>
  </div>
 </form>
</div>