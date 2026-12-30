<style>
.field_set {
	border-color: #606060;
	border-style: solid;
}

.setBorder {
	border-style: solid;
	border-width: 1px;
}

/* a:link {
	//color: #200000;
} */
/* a:link {
	text-decoration: none;
} */
a:visited {
	text-decoration: none;
}

.displaynone {
	display: none;
}

.displayblock {
	display: inline-block;
}
/* .nav>li>a {
    position: relative;
    display: block;
    padding: 14px 10px;
} */
a:hover {
	text-decoration: underline;
}

.ngdialog-content {
	background: #fff !important;
}

.tab-head {
	background: dodgerblue !important;
	color: black;
}

div#dependVisa1>ul {
	margin-left: -43% !important;
}

div#dependVisa>ul {
	margin-top: -75% !important;
}
</style>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			
			<form class="form-horizontal" name="territoryForm" id="profileForm"
				novalidate method="post" ng-init="setForm(this);">
				<div class="row" style="padding-bottom: 5%;">
					<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10">
						<div class="col-sm-4 col-md-4 col-lg-4">
							
							
								<div class="form-group " >
									<label class="col-md-3 control-label">Region  <span
									style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="regionlist"
											property="territory.region"
											ng-model="territory.region"
											 
											friendly-name="region" name="region"
											form-name="territoryForm" validation="required" disabled="LCFlag || CCFlag || ACFlag"></selectivity>

									</div>
								</div>
								
								
								
							
						<div class="form-group ">
									<label class="col-md-3 control-label">Territory Sales Head  <span
									style="color: red;">*</span>
									</label>
									<div class="col-md-5" ng-if = "!isEdit">
										<selectivity list="salesPersonHeadList"
											property="territory.territoryHead"
											ng-model="territory.territoryHead"
											 
											friendly-name="Territory Salse Head" name="Territory Head"
											form-name="territoryForm"  validation="required"></selectivity>

									</div>
									
									<div class="col-md-5" ng-if = "isEdit"><!-- salespersonedit -->
										<selectivity list="salesPersonHeadList"
											property="territory.territoryHead"
											ng-model="territory.territoryHead"
											 
											friendly-name="Territory Salse Head" name="Territory Head"
											form-name="territoryForm"  validation="required"></selectivity>

									</div>
								</div>
							
								
				<!-- 			<div class="form-group ">
									<label class="col-md-3 control-label">Location Category<span
									style="color: red;">*</span>
									</label>
									<div class="col-md-5" ng-if = "!isEdit">
										<selectivity list="locationCategList"
											property="territory.locationCategory"
											ng-model="territory.locationCategory"
											 
											friendly-name="Location Category" name="Location Category"
											form-name="territoryForm"  validation="required"></selectivity>

									</div>
									
									<div class="col-md-5" ng-if = "isEdit">salespersonedit
										<selectivity list="locationCategList"
											property="territory.locationCategory"
											ng-model="territory.locationCategory"
											 
											friendly-name="Location Category" name="Location Category"
											form-name="territoryForm"  validation="required"></selectivity>

									</div>
								</div>
								 -->
								
							
							
							
							
							
						
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">

							<fieldset>
								
								<div class="form-group" ng-if="!CCFlag">
								 <label class="col-md-3 control-label" style="    padding-top: 7px;"> Country<span
									style="color: red;">*</span></label>
								<div class="col-md-5 inputGroupContainer">
									
										<selectivity list="countryList" property="territory.country"
										id="country" ng-model="territory.country" data-toggle="tooltip" title="Please Enter Country"
										name="country"	disabled="LCFlag || CCFlag || ACFlag"
										></selectivity> 
								</div>
							</div>
							
							<div class="form-group" ng-if="CCFlag">
								 <label class="col-md-3 control-label" style="    padding-top: 7px;"> Country<span
									style="color: red;">*</span></label>
								<div class="col-md-5 inputGroupContainer">
									
										<selectivity list="conPropertyList" property="territory.country"
										id="country" ng-model="territory.country" data-toggle="tooltip" title="Please Enter Country"
										name="country"
										></selectivity> 
								</div>
							</div>
							
							
								
								<div class="form-group ">
									<label class="col-md-3 control-label">Territory Sales Person  <span
									style="color: red;">*</span>
									</label>
									<div class="col-md-5" ng-if = "!isEdit">
										<selectivity list="salesPersonList"
											property="territory.territoryPerson"
											ng-model="territory.territoryPerson"
 											friendly-name="Territory Person" name="Territory Person"
											form-name="territoryForm"  validation="required"></selectivity>
 									</div>
									
									
									<div class="col-md-5" ng-if = "isEdit">
										<selectivity list="salesPersonList"
											property="territory.territoryPerson"
											ng-model="territory.territoryPerson"
 											friendly-name="Territory Person" name="Territory Person"
											form-name="territoryForm"  validation="required"></selectivity>
 									</div>
								</div>
								
								
							
								
								
								
							
							
							</fieldset>
						</div>
						
						<div class="col-sm-4 col-md-4 col-lg-4">

							<fieldset>
							<div class="form-group"  ng-if="!ACFlag">
								<label class="col-md-3 control-label">Location(Port) <span
									style="color: red;">*</span></label>
								<div class="col-md-5">
									<!-- <selectivity list="polList" property="territory.location"
										id="location" data-ng-model="territory.location"
										name="location" validation="required"
										friendly-name="location"
										form-name="localForm" disabled="LCFlag"></selectivity>
								</div> -->
								
								<select id="locationId" multiple="multiple" name="locationId"
											ng-model="territory.location" validation="required"
 											ng-options="option.id as option.text for option in portList"
											friendly-name="locationId"    data-dropdownmultiselect>
											
											<option data-ng-repeat="option in portList"
												value="{{getOptionId(option)}}"
												ng-selected="isOptionSelected(option)"
												data-ng-bind-template="{{option.text}}"></option>
												</select>
							</div>
							</div>
							
							
							<div class="form-group"  ng-if="ACFlag">
								<label class="col-md-3 control-label">Location <span
									style="color: red;">*</span></label>
								<div class="col-md-4">
									<!-- <selectivity list="agentPortList" property="territory.location"
										id="location" data-ng-model="territory.location"
										name="location" validation="required"
										friendly-name="location"
										form-name="localForm" disabled="LCFlag"></selectivity> -->
										
										<select id="polID" multiple="multiple" name="multiselect[]"
								ng-model="territory.location" 
								ng-options="option.id as option.text for option in polList"
								friendly-name="polID" data-dropdownmultiselect>

								<option data-ng-repeat="option in polList"
									value="{{getOptionId(option)}}"
									ng-selected="isOptionSelected(option)"
									data-ng-bind-template="{{option.text}}"></option>

							</select>
								</div>
							</div>
							
							<div class="form-group" >
								<label class="col-md-3 control-label">Territory Code <span
									style="color: red;">*</span></label>
								 <div class="col-md-5 inputGroupContainer" ng-if="!isEdit">
									<input type="text" class="form-control input-sm"
										ng-model="territory.territoryCode" name="territoryCode"
										data-message-id="territoryCode" 
										friendly-name="Territory Code " maxlength="40" disabled="true">
								</div> 
								<div class="col-md-5 inputGroupContainer" ng-if="isEdit">
									<input type="text" class="form-control input-sm"
										ng-model="territory.territoryCode" name="territoryCode"
										data-message-id="territoryCode" 
										friendly-name="Territory Code " maxlength="40" validation="required" disabled="true">
								</div>
							</div>
								
								<!-- <div class="form-group">
								<label class="col-md-3 control-label">Description <span
									style="color: red;">*</span></label>
								<div class="col-md-5 inputGroupContainer">
									
										<textarea class="form-control input-sm" 
									property="territory.description" ng-model="territory.description"
									name="description" friendly-name="description" rows="2" validation="required"></textarea>
								</div>
							</div> -->
								
								
								
								
							
								
								
								
							
							
							</fieldset>
						</div>
					</div>
				</div>
				
				<div class="form-actions-tab">
					<div class="row" align="center">
						<div class="col-md-12">
							<button class="btn btn-success" ng-if="!isEdit" type="button"
								ng-click="saveProfile(territoryForm,territory)" ng-disabled="savedisableflag">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" ng-if="isEdit"
							type="button"
								ng-click="updateProfile(territoryForm,territory)">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-info" type="button"
								data-ng-click="resetProfile(territoryForm)">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-danger" type="button"
								data-ng-click="cancel();">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
			
</div>
</div>
</div>
		