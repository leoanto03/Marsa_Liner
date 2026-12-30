<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="agencyForm" novalidate>
				<div class="row">
					<div class="col-sm-2 col-md-2 col-lg-2">
					</div>
					<div class="col-sm-4 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label for="inputPassword" class="control-label col-md-6 col-lg-6" style="font-weight: bold;">Job Name : 
								</label>
								<div class="col-md-6" style="margin-top: 7px;">
									<label>{{agencyJobBean.agencyJobName}}</label>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6" style="font-weight: bold;">Job Category : </label>
									<div class="col-md-6" style="margin-top: 7px;">
										<label>{{agencyJobBean.agencyJobCategory}}</label>
									</div>
							</div>							
						</fieldset>
					</div>
					<div class="col-sm-4 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6" style="font-weight: bold;">Actual Cost : </label>
								<div class="col-md-6" style="margin-top: 7px;">
									<label>{{agencyJobBean.actualCost}}</label>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6" style="font-weight: bold;">Revenue : </label>
								<div class="col-md-6" style="margin-top: 7px;">
									<label>{{agencyJobBean.revenue}}</label>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-2 col-md-2 col-lg-2">
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-danger" type="reset" data-ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>