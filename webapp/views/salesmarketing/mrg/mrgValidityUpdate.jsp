<style>


.ngdialog-content {
	width: 50% !important;
	bottom: 40px !important;
	margin: 2 auto !important;
}
.bootstrap-datetimepicker-widget {
	z-index: 10000 !important;
}
</style>
<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<div>
	<section data-widget-grid id="widget-grid">
		<div class="row">
			<article class="col-sm-12 col-md-12 col-lg-12">
				<div class="panel panel-default panel-default-form">
					<%-- <%@include file="/views/templates/panel-header-form.jsp"%> --%>
					<div class="row  m-n">
  <div class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
   <ol class="breadcrumb inline-block padding-left-0" ng-hide="hideBreadcrumb"><li><a1>Bulk Modify Validity</a1></li></ol>
   <!-- <p>
   <button type="button" class="btn btn-success" data-ng-hide="started" data-ng-click="start()">Start Demo</button>
   <button type="button" class="btn btn-danger" data-ng-show="started" data-ng-click="stop()">Stop Demo</button>
  </p> -->
  </div>
  <div class="col-md-6 text-right padding-right-0">
   <div class="row">
    
    
   </div>
  </div>
 </div>
					<div class="panel-body">
						<div class="widget-body">
							<form class="form-horizontal" name="frmDocument" novalidate
								method="post">
								<div class="row">
									<div class="col-sm-12 col-md-12 col-lg-12">
										<fieldset>

											<div class="form-group">
												<label class="col-md-4 control-label">Valid Till</label>
												<div class="col-md-5">
													<ng-bs3-datepicker data-ng-model="mrgBeandtl.validTill"
														id="validTill" name="validTill"
														value = "dd/mm/yyyy"
														 form-name="validTill"
														friendly-name="validTill" />
												</div>

											</div>
										</fieldset>
									</div>
								</div>
								<br>
								<br>
									<div class="row" align="center">
										<div class="col-md-12">
											<button class="btn btn-success" type="button"
												data-ng-click="validityUpdate(mrgBeandtl.validTill)"
												>
												<i class="fa fa-save"></i> Update
											</button>
										
											<button class="btn btn-danger" type="button"
												data-ng-click="cancel()">
												<i class="fa fa-close"></i> Cancel
											</button>
									</div>
								</div>
							</form>
						</div>
						<!-- end widget content -->
					</div>
					<!-- end widget div -->
				</div>
				<!-- end widget -->
			</article>
			<!-- WIDGET END -->
		</div>
	</section>
</div>

