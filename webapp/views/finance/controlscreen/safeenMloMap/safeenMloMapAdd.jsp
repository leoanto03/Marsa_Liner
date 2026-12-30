<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="safMloMapForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-6" style="margin-left: -7%;">
					
						<div class="form-group">
							<label class="col-md-5 control-label">Safeen MLO</label>
							<div class="col-md-7">
								<selectivity list="SafeenList" property="safMloMap.safcust" 
								    ng-model="safMloMap.safcust" id="safcust" name="safcust"
								    friendly-name="safcust"></selectivity>
							</div>


						</div>
<!-- 						<div class="form-group"> -->
<!-- 							<label class="control-label col-md-5">MARSALINER Address </label> -->
<!-- 							<div class="col-md-4"> -->
<!-- 								<input type="text" class="form-control input-sm" -->
<!-- 									ng-model="safMloMap.gfscustAddress" name="gfscustAddress" -->
<!-- 									friendly-name="gfscustAddress" disabled="true"> -->
<!-- 							</div> -->
<!-- 						</div> -->
<!-- 						<div class="form-group"> -->
<!-- 							<label class="control-label col-md-5">MARSALINER GST </label> -->
<!-- 							<div class="col-md-4"> -->
<!-- 								<input type="text" class="form-control input-sm" -->
<!-- 									ng-model="safMloMap.gfscustGst" name="gfscustGst"  -->
<!-- 									friendly-name="gfscustGst" disabled="true"> -->
<!-- 							</div> -->
<!-- 						</div> -->
					</div>
					<div class="col-sm-6">
					<div class="form-group">
							<label class="col-md-5 control-label">MARSALINER MLO</label>
							<div class="col-md-7">
								<selectivity list="customerList" property="safMloMap.gfscust"
									ng-model="safMloMap.gfscust" id="gfscust" name="gfscust" 
									friendly-name="gfscust" ></selectivity>
							</div>
						</div>		
					</div>		

				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12" style="margin-left: -1%;">
										<button class="btn btn-success" type="button" ng-click="save(safMloMap)">
											<i class="fa fa-save"></i> Save
										</button>

										<button class="btn btn-danger" ng-click="cancel()" type="button">
											<i class="fa fa-close"></i> Cancel
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>

			</form>
		</div>
	</div>
</div>