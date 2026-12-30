<style>
.list-unstyled {
	max-height: 15em;
	overflow-y: auto;
	overflow-x: hidden;
	background: rgb(255, 255, 255);
	border-radius: 4px;
	box-shadow: rgba(0, 0, 0, 0.15) 0px 1px 5px 1px, rgba(0, 0, 0, 0.2) 0px
		10px 16px 0px;
	position: absolute;
	white-space: nowrap;
	z-index: 1000000;
}

.important-message {
	font-weight: bold;
}

/* Button spacing and alignment */
.button-group {
	display: flex;
	justify-content: center;
	gap: 1rem;
	margin-top: 1.5rem;
}

/* Previous button - purple */
.btn-prev {
	background-color: #6f42c1;
	color: #fff;
	border: none;
	padding: 0.5rem 1.25rem;
	border-radius: 4px;
}

/* Save button - green (Bootstrap success already handles this) */
.btn-save {
	padding: 0.5rem 1.25rem;
}

/* Next button - blue */
.btn-next {
	background-color: #007bff;
	color: #fff;
	border: none;
	padding: 0.5rem 1.25rem;
	border-radius: 4px;
}

/* Hover states (optional) */
.btn-prev:hover, .btn-next:hover {
	opacity: 0.85;
}
</style>

<div class="panel-body">
	<div class="tab1-container" style="margin-bottom: 40px;">
		<form id="tab1Form" style="margin-right: 45px;">
			<div class="row book-widget-row form-horizontal">
				<div class="col-sm-12 col-md-9 col-lg-9">
					<fieldset>
						<br>
						<div class="form-group"
							ng-if="rcaSupportTab6.typeofImpactD != 'Other'">
							<label class="col-md-6 control-label">Type of Impact<span
								style="color: red;">*</span></label>
							<div class="col-md-5">
								<selectivity list="typeOfImpactList"
									property="rcaSupportTab6.typeofImpactD" id="typeofImpactD"></selectivity>
							</div>
						</div>

						<div class="form-group"
							ng-if="rcaSupportTab6.typeofImpactD == 'Other'">
							<label class="col-md-6 control-label">Type of Impact<span
								style="color: red;">*</span></label>
							<div class="col-md-5">
								<input type="text" class="form-control input-sm"
									ng-model="rcaSupportTab6.typeofImpactM" name="typeofImpactM" />
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Systems/Modules
								Affected<span style="color: red;">*</span>
							</label>
							<div class="col-md-5">
								<textarea type="text" class="form-control input-sm"
									class="custom-scroll width_250 resize-none" rows="2"
									ng-model="rcaSupportTab6.affectedModule"></textarea>
							</div>

						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Risk Level<span
								style="color: red;">*</span>
							</label>

							<div class="col-md-5 " style="margin-top: 5px;">
								<div class="radio radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" id="L" checked="checked"
										property="rcaSupportTab6.riskLevel" name="L"
										data-ng-model="rcaSupportTab6.riskLevel" value="L"> <i></i>Low
									</label>
								</div>

								<div class="radio  radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" id="M"
										data-ng-model="rcaSupportTab6.riskLevel" value="M"
										property="rcaSupportTab6.riskLevel" checked="checked" name="M">
										<i></i>Medium
									</label>
								</div>

								<div class="radio  radio-inline">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" id="H"
										data-ng-model="rcaSupportTab6.riskLevel" value="H"
										property="rcaSupportTab6.riskLevel" checked="checked" name="H">
										<i></i>High
									</label>
								</div>
							</div>

						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Downtime</label>
							<div class="col-md-5">
								<selectivity list="downtimeNeededList"
									property="rcaSupportTab6.downTimeNeed" id="downTimeNeed"></selectivity>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">Mitigation or
								Rollback Plan</label>
							<div class="col-md-5">
								<selectivity list="rollbackPlanList"
									property="rcaSupportTab6.migOrrollPlan" id="migOrrollPlan"></selectivity>
							</div>
						</div>

						<div class="form-group">
							<label class="col-md-6 control-label">User Impact</label>
							<div class="col-md-5">
								<selectivity list="userImpactList"
									property="rcaSupportTab6.userImpact" id="userImpact"></selectivity>
							</div>
						</div>

					</fieldset>
				</div>
			</div>

			<div class="row" style="margin-top: 15px;">
				<div class="col-md-12 text-center">
					<div class="form-group button-group">
						<button type="button" class="btn btn-prev"
							ng-click="goToPreviousTab()" ng-show="hasPrevious()">
							Previous</button>

						<button type="button" class="btn btn-success btn-save"
							ng-click="save('tab6',rcaSupportTab6)" ng-if="!isEditTab6">Final Save</button>
						
						<button type="button" class="btn btn-success btn-save"
							ng-click="update('tab6',rcaSupportTab6)" ng-if="isEditTab6">Final Update</button>

						<button type="button" class="btn btn-danger btn-cancel"
							ng-click="cancel()">Cancel</button>
						
						<button class="btn btn-info" type="button" ng-click="reset('tab6')" ng-if="!isEditTab6">
							<i class="fa fa-undo"></i> Reset
						</button>

						<button type="button" class="btn btn-next"
							ng-click="goToNextTab()" ng-show="hasNext()">Next</button>
					</div>
				</div>
			</div>

		</form>
	</div>
</div>