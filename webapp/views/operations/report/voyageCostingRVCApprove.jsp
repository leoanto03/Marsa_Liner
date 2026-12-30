<style type="text/css">
.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	width: 70% !important;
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
			name="ProformaDtlBeanForm" novalidate>
			<div class="row">
				<div class="col-sm-12 col-md-12 col-lg-12">
					<fieldset>
						<div class="form-group">
							<label class="col-md-4 control-label">Vessel</span>
							</label>
							<div class="col-md-7">
								<textarea ng-model="voyageCostingRVCReviewDtl.vesselId"
									id="vesselId" name="vesselId"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="vesselId"
									validation="required"   ng-disabled="voyageCostingRVCReviewDtl.vesselId != '' ">
			            		</textarea>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-4 control-label">Voyage</label>
							<div class="col-md-7">
								<textarea ng-model="voyageCostingRVCReviewDtl.voyageNo"
									id="voyageNo" name="voyageNo"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="Voyage"
									validation="required"   ng-disabled="voyageCostingRVCReviewDtl.voyageNo != '' ">
			            </textarea>
							</div>
						</div>
						
						<div class="form-group">
							<label class="control-label col-md-4">Port Rotation</label>
							<div class="col-md-7">
								<textarea ng-model="voyageCostingRVCReviewDtl.portRotation"
									id="portRotation" name="portRotation"
									class="form-control custom-scroll width_100 textareath"
									rows="1" maxlength="800" friendly-name="Port Rotation"
									validation="required"   ng-disabled="voyageCostingRVCReviewDtl.portRotation != '' ">
			            </textarea>
							</div>
						</div>
					</fieldset>
				</div>
				 
			</div>

			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						</button>
								<button type="button"
									class="btn btn-success btn-m" ng-click="approveVoyage(voyageCostingRVCReviewDtl)"
									style="background-color: blue;border-color: blue;"><i class="fa fa-save"></i>Approve Voyage</button>

						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancel()">
							<i class="fa fa-close"></i>Close
						</button>
					</div>
				</div>
			</div>
		</form>

	</div>
</div>

