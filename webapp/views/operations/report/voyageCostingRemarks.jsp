<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>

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
	width: 75%;
	position: absolute;
	top: 20%;
	left: 7%;
	margin: 0 auto;
}

.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}
</style>
<div class="wrapper-md">
	<!--  <div class="panel panel-default panel-default-form">
 -->
	<!-- <div class="panel-heading panel-heading-form font-bold"> -->
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<!-- <ol class="breadcrumb inline-block padding-left-10">
    <li><a>Finance</a></li>
    <li><a>Control Screen</a></li>
    <li><a x-ui-sref="#">Estimates</a>
    </li>
   </ol> -->
		<!-- </div> -->
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">
						<div class="panel-body">
							<form class="form-horizontal" name="PendingWprForm" novalidate>
								<div class="row">
									<div class="col-lg-12">
										<div class="col-lg-12">
											<fieldset>

												<div class="col-lg-4">
													<div class="form-group">
														<label class="col-md-5 control-label bold">Voyage</label>
														<div class="col-md-7">
															<!-- <selectivity list="voyageList" property="estimates.voyageId" id="voyage_id" ></selectivity> -->
															<label class="col-md-4 form-control b-none"
																ng-bind="voyageremarks.voyage"></label>
														</div>
													</div>
												</div>

												<div class="col-lg-4">
													<div class="form-group">
														<label class="col-md-5 control-label bold">Vessel
															Operator</label>
														<div class="col-md-7">
															<!-- <selectivity list="vesselList" property="estimates.vesselCode" id="vesselCode" ></selectivity> -->
															<label class="col-md-4 form-control b-none"
																ng-bind="voyageremarks.vesselOperator"></label>
														</div>
													</div>
												</div>

	                                           <div class="col-lg-4">
													<div class="form-group">
														<label class="col-md-5 control-label bold">Activity</label></label>
														<div class="col-md-7">
															<label class="control-label">{{voyageremarks.activity}}</label>
														</div>
													</div>
												</div>
											


											</fieldset>
										</div>
										<div class="col-lg-12">
											<fieldset>
												<div class="col-lg-4">
													<div class="form-group">
														<label class="col-md-5 control-label bold">Service</label>
														<div class="col-md-7">
															<!-- <input type="text" class="form-control input-sm"
                                                   data-ng-model="estimates.sectorName" /> -->
															<label class="col-md-4 form-control b-none"
																ng-bind="voyageremarks.sectorName"></label>
														</div>
													</div>
												</div>
													<div class="col-lg-4">
													<div class="form-group">
														<label class="col-md-5 control-label bold">Port
															Rotation</label>
														<div class="col-md-7">
															<label class="control-label col-md-12"
																style="">{{voyageremarks.portRotation}}</label>
														</div>
													</div>
												</div>

											</fieldset>
										</div>
									
									</div>
									<div class="col-lg-12"></div>
								</div>
						</div>


						
						</div>




						<table class="table table-bordered" width="100%" role="grid">

							<tr class="active">

								<th colspan=1 class="width_10">Cost Type</th>
								<th colspan=4 class="width_10">Actual</th>
								<th colspan=1 class="width_10">Proforma</th>
								<th colspan=1 class="width_10">Variance</th>
								<th colspan=1 class="width_15">Remarks</th>


							</tr>
							<tr
								ng-repeat-start="(tIndex, objTransrowItem) in voyageremarks.summaryList"
								style="background-color: #d49f9f">
								<td colspan=1 class="width_10">{{objTransrowItem.costType}}</td>
								<td colspan=4 class="width_10">{{objTransrowItem.actual}}</td>
								<td colspan=1 class="width_10">{{objTransrowItem.proforma}}</td>
								<td colspan=1 class="width_10">{{objTransrowItem.difference}}</td>
								<td colspan=1 class="width_15">	<div class="form-group">
								<div>
									<textarea type="text" placeholder="remark"
										ng-model="objTransrowItem.remark" name="remark"
										class="form-control input-sm" maxlength="500"></textarea>
								</div>
							</div></td>
							</tr>
							<tr ng-repeat-end></tr>


						</table>
						
						<div class="form-actions">
						
					
							<button class="btn btn-success"
								ng-click="updateRemarks(voyageremarks)">
								<i class="fa fa-save"></i> Update
							</button>
							
							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>

							<div></div>
						</div>
				</div>

				</form>
		</div>
		</article>
	</div>
	</section>
</div>
</div>
</div>
