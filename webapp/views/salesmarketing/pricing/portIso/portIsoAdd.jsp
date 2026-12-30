<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="PortIsoCreationForm" role="form" novalidate
				method="post">
				<div class="form-group">
					<label class="col-md-4 control-label"> </label>
					<div class="col-md-7">
						<div class="radio radio-inline" style="padding-left: 105px;">
							<label class="i-checks"> <input type="radio"
								class="radiobox style-0" ng-disabled="disabled"
								ng_model="portisocrt.typeOfCustGrp" value="C"
								name="typeOfCustGrp" checked="checked"><i></i><b>
									Port Pair Wise</b>
							</label>
						</div>
						<div class="radio radio-inline">
							<label class="i-checks"> <input type="radio"
								class="radiobox style-0" ng-disabled="disabled"
								ng_model="portisocrt.typeOfCustGrp" value="P"
								name="typeOfCustGrp" checked="checked"><i></i><b>
									Port Wise Loading</b>
							</label>
						</div>
					</div>
				</div>
				<div class="row" ng-if=portisocrt.typeOfCustGrp=='C'>
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label"> Service<span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<selectivity list="sectorList" property="portisocrt.sector"
										id="sector" name="sector" ng-model="portisocrt.sector"
										validation="required" friendly-name="Sector"
										form-name="PortIsoCreationForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> From Port <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<selectivity list="fromportiso" property="portisocrt.fromport"
										id="fromport_id" ng-model="portisocrt.fromport"
										name="fromport" validation="required" friendly-name="Fromport"
										form-name="PortIsoCreationForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> To Port <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<selectivity list="toportiso" property="portisocrt.toport"
										id="toport_id" ng-model="portisocrt.toport" name="toport"
										validation="required" friendly-name="Toport"
										form-name="PortIsoCreationForm"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="row" ng-if=portisocrt.typeOfCustGrp=='P'>
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"> Service<span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<selectivity list="sectorList" property="portisocrt.sector"
										id="sector" name="sector" ng-model="portisocrt.sector"
										validation="required" friendly-name="Sector"
										form-name="PortIsoCreationForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Port <span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<selectivity list="fromportiso" property="portisocrt.portid"
										id="port_id" ng-model="portisocrt.portid" name="portid"
										validation="required" friendly-name="Portid"
										form-name="PortIsoCreationForm"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button"
								class="btn btn-success" ng-click="save(PortIsoCreationForm)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
				<div class="info" " ng-if=portisocrt.typeOfCustGrp=='C' style="font-size: 14px; color: red;">
					<br> <span> &nbsp;&nbsp;&nbsp;Notes <br> <span>
							&nbsp;&nbsp;&nbsp; *This service and port pair will be taken for ISO wise quote picking for invoicing. <br>
				</div>
				<div class="info" " ng-if=portisocrt.typeOfCustGrp=='P' style="font-size: 14px; color: red;">
					<br> <span> &nbsp;&nbsp;&nbsp;Notes <br> <span>
							&nbsp;&nbsp;&nbsp; *This service and port will be taken for ISO wise quote picking for invoicing. <br> <span>
							&nbsp;&nbsp;&nbsp; *The port provided will be considered either as POL or POD in invoicing process. <br>
				</div>
			</form>
		</div>
	</div>
</div>