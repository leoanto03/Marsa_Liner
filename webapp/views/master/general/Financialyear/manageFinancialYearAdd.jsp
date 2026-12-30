<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
 			<div class="panel panel-default panel-default-form">
  				<%@include file="/views/layout/panel-header-form.jsp"%>
  				<div class="panel-body">
			<form class="form-horizontal" name="financialYear" ng-submit="return false">
				<div class="row">

					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-md-6">
							<fieldset>
								<%-- <div class="form-group" data-ng-if="isEdit">
										<label class="col-md-4 control-label">Financial Year Id <spring:message
												code="label.asterisk.symbol"></spring:message></label>
										<div class="col-md-6">
											<input type="text" class="form-control input-sm"
											id="txtfyId" name="fyId" placeholder=""
											ng-model="finYear.fyId" readonly>
										</div>
								</div> --%>

								<div class="form-group">
									<label class="col-md-4 control-label">Financial Year</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											id="txtfyShortId" name="fyShortId" placeholder="2015-16" maxlength="9"
											ng-model="finYear.fyId" validation="required" friendly-name="Financial Year">
									</div>
								</div>

								<div class="form-group">
										<label class="col-md-4 control-label">Remarks</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm"
											id="txtfyId" name="remarkss" placeholder=""
											ng-model="finYear.remarks">
										</div>
								</div>

						</fieldset>
					</div>

					<div class="col-md-6">
						<fieldset>
						<div class="form-group">
							<label class="col-md-4 control-label">Start Date</label>
							<div class="col-md-7">
								<div class="input-group input-append date" id="st_date">
  									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
  									ng-model="finYear.fyFrom" name="Date" id="stDate"
  									validation="required" friendly-name="Start Date">
								 	<span class="input-group-addon add-on">
          								<span class="glyphicon glyphicon-calendar"></span>
      								 </span>
			     				</div>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-4 control-label">End Date</label>
							<div class="col-md-7">
								<div class="input-group input-append date" id="ed_date">
  									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
  									ng-model="finYear.fyTo" name="Date" id="endDate"
  									validation="required" friendly-name="End Date">
								 	<span class="input-group-addon add-on">
          								<span class="glyphicon glyphicon-calendar"></span>
      								 </span>
			     				</div>
							</div>
						</div>
				</fieldset>
			</div>
		</div>
		</div>
		<div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					<button class="btn btn-success" type="button" ng-if="!isEdit"
						ng-click="onSubmit(financialYear,finYear)">
						<i class="fa fa-save"></i> Save
					</button>
					<button class="btn btn-success" type="button" ng-if="isEdit"
						ng-click="onSubmit(financialYear,finYear)">
						<i class="fa fa-save"></i> Update
					</button>
					<button class="btn btn-danger" ng-click="cancel()" type="button">
						<i class="fa fa-close"></i> Cancel
					</button>
				</div>
			</div>
		</div>
				<!-- sub table Ends -->
		</form>
	</div> <!-- /panel-body -->
			</div> <!-- /panel-default -->
		</div>
	</div>
</div>
