<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<input type="hidden" value="${form_code}" id="form_code_id">
				<div class="panel-body">
					<form name="vendoragentmappingForm" class="form-horizontal" novalidate
						method="post">
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									
		                                <div class="form-group">
										<label class="col-md-5 control-label"> Employee <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list = "empList" property = "vendoragentmapping.empId" id = "emp_id"></selectivity>
										     </div>
									      </div>
								    </fieldset>
								</div>
											 
							
									
	                           <div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset> 
									 <div class="form-group">
										<label class="col-md-5 control-label"> Vendor <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list = "vendorList" property = "vendoragentmapping.vendorCode" id = "vendor_id"></selectivity>
							          </div>
									</div>
							</fieldset>
						</div>
				   </div>
						
						
					</form>
					
					<br>
					<br>
					<br>
					<br>
					
					
					
					
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="content">
								<div class="form-actions">
									<div class="row">
										<div class="col-md-12">
											<button ng-model="add" class="btn btn-success" ng-if="!edit"
												class="btn btn-success"
												data-ng-click="onSubmit()">
												<i class="fa fa-save"></i> Save
											</button>

										
										
											<button class="btn btn-danger" type="reset"
												class="btn btn-success" ng-click="cancel()">
												<i class="fa fa-close"></i> Cancel
											</button>
										</div>
									</div>
								</div>
								<!-- /form-actions -->
							</div>
						</div>
					</div>
				</div>
				<!-- /panel-body -->
			</div>
			<!-- /panel-default -->
		</div>
	</div>
</div>
