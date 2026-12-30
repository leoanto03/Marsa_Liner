<style>
input {
	box-sizing: border-box;
	font-family: inherit;
	width: 100%;
	border: 1px solid lightgray;
	border-radius: 3px;
	background: snow;
	color: lightgray;
	font-size: 20px;
}

.ngdialog-content {
    
   height: 500px;
    width: 50% !important;
    
}


 .ui-jqgrid{
    position: relative;
   	margin: 0;
   	overflow:visible;
} 

.ngdialog {
    z-index: 1 ;
}

.selectivity-backdrop {
    background: transparent;
    position: fixed;
     z-index:0 !important;
    top: 0;
    right: 0;
    bottom: 0;
    left: 0;
}



}
</style>



<div id="content">
	<!-- widget grid -->
	<section data-widget-grid id="widget-grid">
		<div class="row">
			<article class="col-sm-12">
				<div data-jarvis-widget="" id="standard-datatable-widget" style="background: #1c0669;color: #fff;"
					class="jarviswidget jarviswidget-sortable jarviswidget-color-pink"
					role="widget" data-widget-attstyle="jarviswidget-color-pink">
					
					
					<div class="col-md-12" style="padding: 10px;background: #1c0669;color: #fff;">
					<div class="col-md-6"> 	
						<h2 class="padding-top-5" style="padding-left: 8px;"> Sales Plan Add</h2> 
					</div>	
					<div class="col-md-6">
						<span style="float:right;"><i class="fa fa-window-close" style="cursor: pointer;" 
								ng-click="cancelInvDtl()"></i></span>
				   </div>	
			</div>	 
					<div role="content">
						<div class="widget-body">
							<form class="form-horizontal" name="pluginform">
					
							<div
								class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all"
								st-table="displayedCollection" st-safe-src="rowCollection"
								style="border: 5px solid #ccc0 !important;">
								
								<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-12 col-md-12 col-lg-12 trWidth">
							<fieldset>
								<div style="padding-top: 29px;">
									<label class="col-md-4 control-label">Customer</label>
									<div class="col-md-5" >
										<input type="text" class="form-control input-sm" style="width: 140%;"
										name="customer_id" id="customer_id" form-name="salescallForm"
										ng-model="salesPlan.customer_id" disabled="true"
										typeahead="ac.text as ac.text for ac in customCustomerList| filter:$viewValue |limitTo:50 "  
										typeahead-min-length='1' typeahead-input-formatter="fetchSelectedCustomerName($model,salesPlan)"
										friendly-name="Customer"/>
										
										
									</div>
								</div>


								<div style="padding-top: 45px;">
									<label class="col-md-4 control-label">Activity</label>
									<div class="col-md-5">
										<input type="text" class="form-control"
											ng-model="salesPlan.activity" name="Remarks"
											validation="required" form-name='salesPlanForm'
											friendly-name="Activity">
									</div>
								</div>

								<div style="padding-top: 45px;">
									<label class="col-md-4 control-label">Location</label>
									<div class="col-md-5">
									
									<input type="text" class="form-control"
											ng-model="salesPlan.cntry_id" name="cntry_id"
											validation="required" form-name='salesPlanForm'
											friendly-name="Location">
											
										
								</div>
								</div>
								
								
								<div style="padding-top: 45px;">
									<label class="col-md-4 control-label "> Mode</label>
									<div class="col-md-5" style="width: 31%;">
									<selectivity list="modeList" property="salesPlan.mode"
											 id="mode"
											name="mode" form-name="salesPlanForm"
											ng-model="salesPlan.mode" 
											friendly-name="Mode"></selectivity>
									
										
									</div>

								</div>

								<!-- <div style="padding-top: 45px;">
									<label class="col-md-4 control-label "> Assigned By </label>
									<div class="col-md-5" style="width: 31%;">
									<selectivity list="empList" id="assigned_by"
											name="assigned_by" property="salesPlan.assigned_by"
											ng-model="salesPlan.assigned_by" 
											 friendly-name="AssignedBy"
											form-name="salesPlanForm"></selectivity>
									
										
									</div>

								</div> -->

								<div style="padding-top: 45px;">
									<label class="col-md-4 control-label ">Remarks </label>
									<div class="col-md-5" >
										
											<textarea  type="text" class="form-control input-sm"
															name="note"   style="width: 209px;"
															class="custom-scroll width_250 resize-none" rows="3"
															property="salesPlan.remarks" id="note{{trIndex}}" ng-model="salesPlan.remarks"
															 form-name='salesPlanForm'  name="Remarks" >
															</textarea>
									</div>
									

								</div>
								
								<div style="padding-top: 80px;">
									<label class="col-md-4 control-label ">Date </label>
									<div class="col-md-5" style="width: 63%;">
										<div class="input-group input-append date" id="ap_fromDate">
			   									<ng-bs3-datepicker data-ng-model="salesPlan.start_date"
							name="outTime" 
						 friendly-name="Out Time" validation="required" />
							     				</div>
									</div>

								</div>

							</fieldset>
						</div>
						
						
					</div>
					
					
								<div class="col-sm-12 col-md-12 col-lg-12">
									<div class="content">
										<div class="form-actions">
											<div class="row">

												<div class="col-md-12">


													<button class="btn btn-success"  type="button"
													ng-click="save(salesPlan,salesPlanForm)">
													<i class="fa fa-save"></i> Save
												</button>
													
													

													<button class="btn btn-danger" type="button"
								data-ng-click="cancelInvDtl()">
								<i class="fa fa-close"></i> Cancel
							</button>
												</div>
											</div>
										</div>
									</div>
								</div>
							
								
						</div>
							
							</form>
							<br>

							
							





						</div>
						
					</div>

					
				</div>
				</article>
				</div>
				</section>
				</div>
				
