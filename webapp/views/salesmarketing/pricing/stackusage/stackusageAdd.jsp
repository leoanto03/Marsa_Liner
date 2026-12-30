<style>
.ui-select-bootstrap .pull-left {
	float: left !important;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="stackusageForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<div class="input-group">
										<selectivity list="mloList" property="stackusage.mlo"
											id="mlo_id" ng-model="stackusage.mlo" name="mlo_id"
											validation="required" friendly-name="CUSTOMER"
											form-name="stackusageForm"  ></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('MLO')" style="margin-top: -4px">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>



								</div>
							</div>

							<div class="form-group ">
								<label class="col-md-5 control-label">M20</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.m20"
										class="form-control input-sm text-right">

								</div>
							</div>

							<div class="form-group ">
								<label class="col-md-5 control-label">D20</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.d20"
										class="form-control input-sm text-right">

								</div>
							</div>


							<div class="form-group ">
								<label class="col-md-5 control-label">R20</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.r20"
										class="form-control input-sm text-right">

								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">OOG40</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.oog40"
										class="form-control input-sm text-right">

								</div>
							</div>
							
								<div class="form-group ">
								<label class="col-md-5 control-label"> IMCO 5.1 / 5.2 20</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.imco5120"
										class="form-control input-sm text-right">

								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Ex-Voyage</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.exvoyage"
										class="form-control input-sm" 	validation="required"
										id="exvoyage" friendly-name="Ex-Voyage" name="exvoyage" >

								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">M40</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.m40"
										class="form-control input-sm text-right">

								</div>
							</div>

							<div class="form-group ">
								<label class="col-md-5 control-label">D40</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.d40"
										class="form-control input-sm text-right">

								</div>
							</div>

							<div class="form-group ">
								<label class="col-md-5 control-label">R40</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.r40"
										class="form-control input-sm text-right">

								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">RI20</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.ri20"
										class="form-control input-sm text-right">

								</div>
							</div>
								
								<div class="form-group ">
								<label class="col-md-5 control-label"> IMCO 5.1 / 5.2 40</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.imco5140"
										class="form-control input-sm text-right">

								</div>
							</div>
						</fieldset>
						
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Next-Voyage</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.nextvoyage"
										class="form-control input-sm " validation="required"
										id="nextvoyage" friendly-name="Next-Voyage" name="nextvoyage"  >


								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">M45</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.m45"
										class="form-control input-sm text-right">

								</div>
							</div>

							<div class="form-group ">
								<label class="col-md-5 control-label">D45</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.d45"
										class="form-control input-sm text-right">

								</div>
							</div>

							<div class="form-group ">
								<label class="col-md-5 control-label">OOG20</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.oog20"
										class="form-control input-sm text-right">

								</div>
							</div>

							<div class="form-group ">
								<label class="col-md-5 control-label">RI40</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackusage.ri40"
										class="form-control input-sm text-right">

								</div>
							</div>

						</fieldset>
					</div>


				</div>

				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-if="!edit"
											ng-click="submit()">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-success" type="button" ng-if="edit"
											ng-click="submitupdate()">
											<i class="fa fa-save"></i> Update
										</button>
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Cancel
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>

</div>
