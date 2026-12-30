<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>

		<div class="panel-body">
			<form name="deploymentAlertForm" class="form-horizontal" novalidate>
				<div class="row">

					<!-- ================= COMPOSE ================= -->
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>
							<legend class="da-legend">Compose Alert</legend>

							<div class="da-clock">
								<i class="fa fa-clock-o"></i>
								Current UAE time (GST): <strong>{{uaeNow}}</strong>
								<span class="da-help">— enter Start/End in this time.</span>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Severity <span style="color:red">*</span></label>
								<div class="col-md-8">
									<select class="form-control input-sm" ng-model="doc.severity"
										ng-options="s.code as s.name for s in severityList"></select>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Message <span style="color:red">*</span></label>
								<div class="col-md-8">
									<textarea class="form-control input-sm" rows="3" maxlength="500"
										ng-model="doc.message" ng-change="onMessageEdit()"
										placeholder="Pick a start time to auto-fill this, or type your own message."></textarea>
									<label class="da-help" style="font-weight:normal; margin-top:4px;">
										<input type="checkbox" ng-model="autoMessage" ng-change="regenIfAuto()" />
										Auto-generate from the selected time (times are UAE / GST)
									</label>
									<span class="help-block da-help">{{ (doc.message || '').length }}/500</span>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Start Time <span style="color:red">*</span></label>
								<div class="col-md-8">
									<div class="da-flex">
										<input type="datetime-local" class="form-control input-sm"
											ng-model="doc.startTime" ng-change="onScheduleChange()" />
										<button type="button" class="btn btn-sm btn-info da-inline-btn"
											ng-click="setStartNow()">Now</button>
									</div>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Duration (mins)</label>
								<div class="col-md-8">
									<input type="number" min="1" class="form-control input-sm text-right"
										ng-model="doc.durationMins" ng-change="onScheduleChange()" />
									<span class="help-block da-help">Sets the end time from the start time.</span>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">End Time <span style="color:red">*</span></label>
								<div class="col-md-8">
									<input type="datetime-local" class="form-control input-sm" ng-model="doc.endTime" />
								</div>
							</div>

							<div class="form-actions text-center" style="margin-top:15px;">
								<button class="btn btn-success" type="button" ng-click="saveEnable()">
									<i class="fa fa-bullhorn"></i> Save &amp; Enable
								</button>
								<button class="btn btn-info" type="button" ng-click="reset()">
									<i class="fa fa-undo"></i> Reset
								</button>
							</div>
						</fieldset>
					</div>

					<!-- ================= LIVE / PREVIEW ================= -->
					<div class="col-sm-12 col-md-6 col-lg-6">
						<fieldset>
							<legend class="da-legend">Currently Live</legend>

							<div ng-if="!current" class="alert alert-info">
								No alert is currently enabled.
							</div>

							<div ng-if="current">
								<div class="deployment-alert-bar da-preview" ng-class="severityClass(current.severity)">
									<i class="fa fa-exclamation-triangle"></i>
									<span class="da-msg">{{current.message}}</span>
								</div>
								<table class="table table-condensed da-current-tbl">
									<tr><th>Severity</th><td>{{current.severity}}</td></tr>
									<tr><th>Start</th><td>{{current.startTime}}</td></tr>
									<tr><th>End</th><td>{{current.endTime}}</td></tr>
									<tr><th>Enabled By</th><td>{{current.createdBy}}</td></tr>
								</table>
								<div class="text-center">
									<button class="btn btn-danger" type="button" ng-click="disable(current.noticeId)">
										<i class="fa fa-ban"></i> Disable Alert
									</button>
								</div>
							</div>

							<p class="da-help" style="margin-top:15px;">
								The banner appears on every page while the alert is enabled and the
								current time is between its start and end. It hides automatically
								after the end time, or when you disable it.
							</p>
						</fieldset>
					</div>
				</div>

				<!-- ================= HISTORY ================= -->
				<div class="row">
					<div class="col-md-12">
						<legend class="da-legend">Recent Alerts</legend>
						<div class="table-responsive">
							<table class="table table-striped table-bordered table-hover no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th>Message</th>
										<th class="width_10">Severity</th>
										<th class="width_10">Start</th>
										<th class="width_10">End</th>
										<th class="width_10">Status</th>
										<th class="width_10">By</th>
										<th class="width_10 text-center">Action</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr ng-repeat="row in history">
										<td>{{row.message}}</td>
										<td>{{row.severity}}</td>
										<td>{{row.startTime}}</td>
										<td>{{row.endTime}}</td>
										<td>
											<span class="label"
												ng-class="{'label-success':row.statusLabel=='Active','label-info':row.statusLabel=='Scheduled','label-default':row.statusLabel=='Expired','label-warning':row.statusLabel=='Disabled'}">
												{{row.statusLabel}}
											</span>
										</td>
										<td>{{row.createdBy}}</td>
										<td class="text-center">
											<span ng-if="row.active=='Y'" class="delete-button" style="cursor:pointer;"
												ng-click="disable(row.noticeId)" tooltip="Disable">
												<i class="fa fa-ban text-danger-dker"></i>
											</span>
										</td>
									</tr>
									<tr ng-if="history.length == 0">
										<td colspan="7" class="text-center">No alerts yet.</td>
									</tr>
								</tbody>
							</table>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
