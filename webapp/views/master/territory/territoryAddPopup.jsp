<style>
.field_set {
	border-color: #606060;
	border-style: solid;
}

.setBorder {
	border-style: solid;
	border-width: 1px;
}

 <style>
.toggleBlock-currsor {
	cursor: pointer;
}

#otherBlock table>tbody>tr>td {
	padding: 2px !important;
}

.ngdialog-overlay {
	
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 92%;
	position: absolute;
	top: 15%;
	left: 4%;
	margin: 0 auto;
}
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
		<%@include file="/views/templates/panel-header-form.jsp"%>
		<div class="panel-body">
			
			<form class="form-horizontal" name="territoryForm" id="profileForm"
				novalidate method="post" ng-init="setForm(this);">
				<div class="row" style="padding-bottom: 5%;">
					<div class="col-sm-12 col-md-12 col-lg-12 padding-top-10">
						<div class="col-sm-4 col-md-4 col-lg-4">
							
							
							<div class="form-group">
								<label class="col-md-3 control-label">Territory Code <span
									style="color: red;">*</span></label>
								<div class="col-md-5 inputGroupContainer" ng-if="!isEdit">
									<input type="text" class="form-control input-sm"
										ng-model="territory.territoryCode" name="territoryCode"
										data-message-id="territoryCode" 
										friendly-name="Territory Code " maxlength="40" validation="required" disabled="true">
								</div>
								<div class="col-md-5 inputGroupContainer" ng-if="isEdit">
									<input type="text" class="form-control input-sm"
										ng-model="territory.territoryCode" name="territoryCode"
										data-message-id="territoryCode" 
										friendly-name="Territory Code " maxlength="40" validation="required" disabled="true">
								</div>
							</div>
							
							
						<div class="form-group ">
									<label class="col-md-3 control-label">Territory Sales Head  <span
									style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="employeeList"
											property="territory.territoryHead"
											ng-model="territory.territoryHead"
											 
											friendly-name="Territory Salse Head" name="Territory Head"
											form-name="territoryForm"  validation="required" ></selectivity>

									</div>
								</div>
							
								
							
								
								
							
							
							
							
							
						
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">

							<fieldset>
								
								
								<div class="form-group ">
									<label class="col-md-3 control-label">Region  <span
									style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="regionlist"
											property="territory.region"
											ng-model="territory.region"
											 
											friendly-name="region" name="region"
											form-name="territoryForm" validation="required" disabled="true"></selectivity>

									</div>
								</div>
								
								<div class="form-group ">
									<label class="col-md-3 control-label">Territory Sales Person  <span
									style="color: red;">*</span>
									</label>
									<div class="col-md-5">
										<selectivity list="employeeList"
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
							
							<div class="form-group">
								 <label class="col-md-3 control-label" style="    padding-top: 7px;"> Country<span
									style="color: red;">*</span></label>
								<div class="col-md-5 inputGroupContainer">
									
										<selectivity list="countryList" property="territory.country"
										id="country" ng-model="territory.country" data-toggle="tooltip" title="Please Enter Country"
										name="country"	 disabled="true"
										></selectivity> 
								</div>
							</div>
								
								
								<div class="form-group">
								<label class="col-md-3 control-label">Description <span
									style="color: red;">*</span></label>
								<div class="col-md-5 inputGroupContainer">
									
										<textarea class="form-control input-sm" 
									property="territory.description" ng-model="territory.description"
									name="description" friendly-name="description" rows="2" validation="required"></textarea>
								</div>
							</div>
								
								
								
								
							
								
								
								
							
							
							</fieldset>
						</div>
					</div>
				</div>
				
				<div class="form-actions-tab">
					<div class="row" align="center">
						<div class="col-md-12">
							<button class="btn btn-success" ng-if="!isEdit" type="button"
								ng-click="save(territoryForm,territory)">
								<i class="fa fa-save"></i> Save
							</button>
 							<button class="btn btn-info" type="button"
								data-ng-click="resetProfile(territoryForm)">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-danger" type="button"
								data-ng-click="closePop()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
			
</div>
</div>
</div>
		