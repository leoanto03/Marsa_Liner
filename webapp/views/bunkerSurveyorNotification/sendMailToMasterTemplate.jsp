<style type="text/css">
.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	width: 80% !important;
	bottom: 60px !important;
	margin: 2 auto !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" method="POST"
			name="SurveyorNotificationBeanForm" novalidate>
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<fieldset>
						<div class="form-group">
							<label class="col-md-4 control-label"> BC NO <span
								style="color: red;"></span>
							</label>
							<div class="col-md-5">
								<textarea ng-model="SurveyorNotificationBean.bunkerConf"
									id="address" name="bunkerConf"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="bunkerConf"
									validation="required"   ng-disabled="SurveyorNotificationBean.bunkerConf != '' ">
			            </textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-4 control-label"> Email ID <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<textarea ng-model="SurveyorNotificationBean.emailId"
									id="emailId" name="emailId"
									class="form-control custom-scroll width_100 textareath"
									rows="2"  maxlength="800" friendly-name="emailId"
									validation="required"    ng-disabled="SurveyorNotificationBean.emailId != '' ">
			            </textarea>
							</div>
						</div>
						<div class="form-group">
							<label class="control-label col-md-4"> Remarks <span
								style="color: red;">*</span>

							</label>
							<div class="col-md-5">
								<textarea data-ng-model="SurveyorNotificationBean.emailRemarks"
									id="emailRemarks" name="emailRemarks"
									class="form-control custom-scroll width_100 textareath"
									rows="4"   maxlength="800" friendly-name="emailRemarks"
									validation="required"  >
			            </textarea>
							</div>
						</div>


						<div class="form-group">
							<label class="col-md-4 control-label"> Notes <span
								style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<textarea data-ng-model="SurveyorNotificationBean.emailNotes"
									id="emailNotes" name="emailNotes"
									class="custom-scroll width_100 textareath" rows="4"   
									friendly-name="emailNotes" maxlength="800" validation="required">
	            </textarea>
							</div>
						</div>

					</fieldset>
				</div>
				 
			</div>

			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">

						<button class="btn btn-success"
							ng-click=sendMailToMaster(SurveyorNotificationBean)
							type="button">
							<i class="fa fa-save"></i> Send Mail to Master
						</button>

						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancel()">
							<i class="fa fa-close"></i> Close
						</button>
					</div>
				</div>
			</div>
		</form>

	</div>
</div>

