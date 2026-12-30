<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="documentInfoForm" role="form">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset>
							<div class="col-md-12">
								<div class="form-group">
									<div class="col-md-4">

										<label class="col-md-5 control-label"
											style="margin-left: 61%;"> <b>Voyage</b> </label>
									</div>
									<div class="col-md-4">
									<label><b>{{feedbackData.voyage}}</b></label>
										<!-- <input class="form-control" id="booking" name="booking"
											data-ng-model="feedbackData.voyage">
 -->
									</div>
								</div>
							</div>

							<div class="col-md-12">
								<div class="form-group">
									<div class="col-md-4">

										<label class="col-md-5 control-label"
											style="margin-left: 61%;"> Booking </label>
									</div>
									<div class="col-md-4">
										<input class="form-control" id="booking" name="booking"
											data-ng-model="feedbackData.booking">

									</div>
									<div class="col-md-2">
										<select class="form-control"
											ng-model="feedbackData.bookingratingCode"
											ng-options="doc.ratingCode as doc.ratingName for doc in ratingList">
											<option value="" selected="selected">Select</option>
										</select>

									</div>
								</div>
							</div>
							<div class="col-md-12">
								<div class="form-group">
									<div class="col-md-4">

										<label class="col-md-4 control-label"
											style="margin-left: 61%;"> Planning </label> <label
											class="col-md-1 control-label"> </label>
									</div>
									<div class="col-md-4">
										<selectivity list="planninglist"
											property="feedbackData.planning" id="planning"></selectivity>
									</div>
									<div class="col-md-2">
										<select class="form-control"
											ng-model="feedbackData.planningratingCode"
											ng-options="doc.ratingCode as doc.ratingName for doc in ratingList">
											<option value="" selected="selected">Select</option>
										</select>

									</div>
								</div>
							</div>
							<div class="col-md-12">

								<div class="form-group">
									<div class="col-md-4">
										<label class="col-md-4 control-label"
											style="margin-left: 61%;"> Operation </label> <label
											class="col-md-1 control-label"> </label>
									</div>
									<div class="col-md-4">
										<selectivity list="operationlist"
											property="feedbackData.operation" id="operation"></selectivity>
									</div>
									<div class="col-md-2">
										<select class="form-control"
											ng-model="feedbackData.operationratingCode"
											ng-options="doc.ratingCode as doc.ratingName for doc in ratingList">
											<option value="" selected="selected">Select</option>
										</select>

									</div>
								</div>
							</div>
							<div class="col-md-12">

								<div class="form-group">
									<div class="col-md-4">

										<label class="col-md-4 control-label"
											style="margin-left: 61%;"> Trade </label> <label
											class="col-md-1 control-label"> </label>
									</div>
									<div class="col-md-4">
										<selectivity list="tradelist" property="feedbackData.trade"
											id="trade"></selectivity>
									</div>
									<div class="col-md-2">
										<select class="form-control"
											ng-model="feedbackData.traderatingCode"
											ng-options="doc.ratingCode as doc.ratingName for doc in ratingList">
											<option value="" selected="selected">Select</option>
										</select>

									</div>
								</div>
							</div>
							<div class="col-md-12">

								<div class="form-group">
									<div class="col-md-4">
										<label class="col-md-4 control-label"
											style="margin-left: 61%;"> Transhipment </label> <label
											class="col-md-1 control-label"> </label>
									</div>
									<div class="col-md-4">
										<selectivity list="transhipmentlist"
											property="feedbackData.transhipment" id="transhipment"></selectivity>
									</div>
									<div class="col-md-2">
										<select class="form-control"
											ng-model="feedbackData.transhipmentratingCode"
											ng-options="doc.ratingCode as doc.ratingName for doc in ratingList">
											<option value="" selected="selected">Select</option>
										</select>

									</div>
								</div>
							</div>
							<div class="col-md-12">

								<div class="form-group">
									<div class="col-md-4">

										<label class="col-md-4 control-label"
											style="margin-left: 61%;"> Commerical Bunkering </label> <label
											class="col-md-1 control-label"> </label>
									</div>
									<div class="col-md-4">
										<selectivity list="bunkerlist" property="feedbackData.bunker"
											id="bunker"></selectivity>
									</div>
									<div class="col-md-2">
										<select class="form-control"
											ng-model="feedbackData.bunkerratingCode"
											ng-options="doc.ratingCode as doc.ratingName for doc in ratingList">
											<option value="" selected="selected">Select</option>
										</select>

									</div>
								</div>
							</div>
							<div class="col-md-12">

								<div class="form-group">
									<div class="col-md-4">

										<label class="col-md-4 control-label"
											style="margin-left: 61%;"> Agent </label> <label
											class="col-md-1 control-label"> </label>
									</div>
									<div class="col-md-4">
										<selectivity list="agentList" property="feedbackData.agent"
											id="agent"></selectivity>
									</div>
									<div class="col-md-2">
										<select class="form-control"
											ng-model="feedbackData.agentratingCode"
											ng-options="doc.ratingCode as doc.ratingName for doc in ratingList">
											<option value="" selected="selected">Select</option>
										</select>

									</div>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<%-- <security:authorize access="hasRole('${form_code}_${search}')"> --%>
							<button class="btn btn-success"
								ng-click="saveFeedback(feedbackData)" type="submit">Save</button>
							<%-- 					       </security:authorize>
 --%>

							<button class="btn btn-danger " type="button" id="cancel"
								ng-model="cancel" ng-click="cancelfeedback();">
								<i class="fa fa-close"></i> Cancel
							</button>
							
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
</div>
</div>