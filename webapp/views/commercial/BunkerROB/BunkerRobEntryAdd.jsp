<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form class="form-horizontal" name="BunkerROBForm" ng-submit="save(BunkerTypeForm,BunkerTypeData,BunkerTypeDataValidateData)" novalidate>
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
      <fieldset>
              	   <div class="col-md-6">
								 <div class="form-group">
										<label class="col-md-5 control-label"> Vessel </label>
										<div class="col-md-6">
											<selectivity list="vesselList"
												property="vesselPerf.vesselCode" id="vesselCode"
												name="vesselCode" ng-model="vesselPerf.vesselCode"
												friendly-name="vesselCode" form-name="BunkerROBForm"></selectivity>
										</div>
									</div> 
									<div class="form-group">
										<label class="col-md-5 control-label">Last Port </label>
										<div class="col-md-6">
											<input  property="vesselPerf.lastPort" ng-disabled="true"
												id="lastPort" name="lastPort" ng-model="vesselPerf.lastPort"
												friendly-name="lastPort" form-name="BunkerROBForm">
										</div>
									</div>  
									<div class="form-group">
										<label class="col-md-5 control-label"> LSGO </label>
										<div class="col-md-6">
											<input  property="vesselPerf.lsgo" type = "number"
												id="lsgo" name="lsgo" ng-model="vesselPerf.lsgo"
												friendly-name="lsfo" form-name="BunkerROBForm">  MT
										</div>
									</div>
	<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">
											Date <span style="color: red;">*</span>
										</label>
											<div class="col-md-6">
											<ng-bs3-datepicker
												data-ng-model="vesselPerf.date"
												id="Date" name="Date"
												form-name="BunkerROBForm"
												friendly-name="Date" validation="required" />
										</div>
									</div>

								</div>
								<div class="col-md-6">   
									<div class="form-group">
										<label class="col-md-5 control-label"> Voyage </label>
										<div class="col-md-6">
											<selectivity list="voaygeList"
												property="vesselPerf.voyageCode" id="voyageCode"
												name="voyageCode" ng-model="vesselPerf.voyageCode"
												friendly-name="voyageCode" form-name="BunkerROBForm"></selectivity>
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-5 control-label"> LSFO </label>
										<div class="col-md-6">
											<input   property="vesselPerf.lsfo" type = "number"
												id="lsfo" name="lsfo" ng-model="vesselPerf.lsfo"
												friendly-name="lsfo" form-name="BunkerROBForm">  MT 
										</div>
									</div> 
										<div class="form-group">
										<label class="col-md-5 control-label"> VSFO </label>
										<div class="col-md-6">
											<input   property="vesselPerf.vsfo" type = "number"
												id="vsfo" name="vsfo" ng-model="vesselPerf.vsfo"
												friendly-name="vsfo" form-name="BunkerROBForm">  MT 
										</div>
									</div> 
									
										<div class="form-group">
										<label class="col-md-5 control-label"> VSGO </label>
										<div class="col-md-6">
											<input   property="vesselPerf.vsgo" type = "number"
												id="vsgo" name="vsgo" ng-model="vesselPerf.vsgo"
												friendly-name="vsgo" form-name="BunkerROBForm">  MT 
										</div>
									</div> 
								</div>
      </fieldset>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button class="btn btn-success" ng-if="!edit" ng-click="savebunkerRobEntry(BunkerROBForm,vesselPerf)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button class="btn btn-success" ng-if="edit" ng-click="savebunkerRobEntry(BunkerROBForm,vesselPerf)">
        <i class="fa fa-save"></i>
        Update
       </button>
       <button class="btn btn-info" type="button" ng-click="reset()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       <button class="btn btn-danger" ng-click="cancelb()" type="button">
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