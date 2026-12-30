<style>
.ngdialog-content{
	width: 50% !important;
  	bottom: 160px !important;
  	margin: 0 auto !important;
}
</style>
<div class="wrapper-md " ng-init="FetchContainerList();">
	<div class="panel panel-default panel-default-form">
	<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel panel-default panel-default-form ">
			 
		<div class="panel-body">
			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">
						<div class="panel-body">
							<form class="form-horizontal" name="emailBankAddForm" novalidate>
								<div class="row">
									<div class="col-sm-12 col-md-4 col-lg-6">
								      <fieldset>
										
								         <div class="form-group">
								            <label class="col-md-7 control-label">Customer Category<span style="color: red;">*</span></label>
								            <div class="col-md-5">
												<selectivity  list="custCategoryList" property="emailbank.customercategory" id="pol"></selectivity>
								            </div>
								         </div>
								         <div class="form-group">
								            <label class="col-md-7 control-label">Customer<span style="color: red;">*</span></label>
								            <div class="col-md-5">
												<selectivity  list="mloList" property="emailbank.customer" id="pol"></selectivity>
								            </div>
								         </div>
								         <div class="form-group">
								            <label class="col-md-7 control-label">Email Id<span style="color: red;">*</span></label>
								            <div class="col-md-5">
												<textarea rows="5" cols="50" type="text" class="form-control input-sm ng-pristine ng-valid ng-valid-maxlength ng-touched" name="mailid" ng-model="emailbank.mailid" id="mailid" maxlength="auto" style=""></textarea>
								            </div>
								         </div>
								         
								         
										
								         									       
								      </fieldset>
						    	 </div>
						    	 
								</div>
								
								<div class="form-actions">
									<div class="row">
										<div class="col-md-12">
											<button class="btn btn-success"
												ng-if="!isEdit" type="submit" ng-click="save(emailBankAddForm,emailbank,rateControlValidate)">
												<i class="fa fa-save"></i> Save
											</button>
											<button class="btn btn-success"
												ng-if="isEdit" type="submit" ng-click="update(emailBankAddForm,emailbank,rateControlValidate)">
												<i class="fa fa-save"></i> Update
											</button>
											<button class="btn btn-danger" ng-click="cancel()" type="button" >
												<i class="fa fa-close"></i> Cancel
											</button>
										</div>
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
