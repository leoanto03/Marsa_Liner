<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="CompanyDetailsMasterForm">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>

							<div class="form-group">
								<label class="col-md-4 control-label"> Customer Type Code <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" maxlength=6
										ng-model="CompanyDetailsMasterData.customerCode" name="customerCode"
										validation="required" form-name="CompanyDetailsMasterForm"
										friendly-name="customerCode" ng-disabled="true">
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label"> Customer Type Name<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" maxlength=6
										ng-model="CompanyDetailsMasterData.customername" name="CustomerName"
										validation="required" form-name="CompanyDetailsMasterForm"
										friendly-name="customername" ng-disabled="true">
								</div>						
									</div>


					<div class="form-group">
								<label class="col-md-4 control-label"> Customer Type Description<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" maxlength=6
										ng-model="CompanyDetailsMasterData.customerDesc" name="customerDesc"
										validation="required" form-name="CompanyDetailsMasterForm"
										friendly-name="customerDesc" ng-disabled="true">
								</div>						
									</div>
							
																	</fieldset>
					</div>

<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							
							<div class="form-group">
									<label class="col-md-4 control-label"> Created By</label>
									<div class="col-md-5">
										<!--          <input type="text" class="text-left form-control input-sm"
          name="modifiedBy" ng-model="surchargeData.modifiedBy:" > -->
										<label class="col-md-12 control-label"
											style="text-align: left;">{{CompanyDetailsMasterData.createdBy}}</label>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Created Date</label>
									<div class="col-md-5">
										<!--          <input type="text" class="text-left form-control input-sm"
          name="modifiedDate" ng-model="surchargeData.modifiedDate" > -->
										<label class="col-md-12 control-label"
											style="text-align: left;">{{CompanyDetailsMasterData.createdDate}}</label>
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-4 control-label"> Modified By</label>
									<div class="col-md-5">
										<label class="col-md-12 control-label"
											style="text-align: left;">{{CompanyDetailsMasterData.modifiedBy}}</label>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Modified Date</label>
									<div class="col-md-5">
										<!--          <input type="text" class="text-left form-control input-sm"
          name="modifiedDate" ng-model="surchargeData.modifiedDate" > -->
										<label class="col-md-12 control-label"
											style="text-align: left;">{{CompanyDetailsMasterData.modifiedDate}}</label>
									</div>
								</div>


													</fieldset>
					</div>
					
				</div>
				<br>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">							
						
							
							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

