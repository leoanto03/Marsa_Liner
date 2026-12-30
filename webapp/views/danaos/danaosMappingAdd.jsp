<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
   <div class="panel-body">
			<form class="form-horizontal" name="danaosMappingForm" role="form">
				<div class="row book-widget-row">
					<div class="col12" align="center">
						<div class="col-sm-7">
								<div class="form-group">
									<label> <b>Simatech-Danaos Account Head Mapping</b>
									</label>
								</div>
						</div>
						<div class="col-sm-5">
								<div class="form-group">
									<label><b> Simatech-Danaos Supplier Mapping</b>
									</label>
								</div>
						</div>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12">
						<!-- <div class="col-sm-6 col-md-6 col-lg-6"> -->
							<div class="col-sm-3">
								<div class="form-group">
									<label class="col-md-5 control-label danousmapping-padding">Sima Account Head
							    	</label>
								<!-- </div>-->
									<div class="col-sm-7"> 
									 <selectivity  list="iwsAcHeadList" property="danaosMappingData.iwsAccountHead" id="iwsAccountHead" object="simaAccObj"></selectivity>
									 </div>
								</div>
							</div>
							<div class="col-sm-3">
								<div class="form-group">
									<label class="col-md-5 control-label danousmapping-padding">Danaos Account Head
							    	</label>
								<!-- </div> -->
									<div class="col-sm-7">
									 <selectivity  list="danoasAcHeadList" property="danaosMappingData.danaosAccountHead" id="danaosAccountHead" object="danaosAccObj"></selectivity>
									</div>
								</div>
							</div>
						<!-- <div class="col-sm-6 col-md-6 col-lg-6"> -->
							<div class="col-sm-3">
								<div class="form-group">
									<label class="col-md-5 control-label">Sima Supplier
							    	</label>
								<!-- </div> -->
									<div class="col-sm-7">
										<selectivity  list="iwsSupplierList" property="danaosMappingData.iwsSupplier" id="iwsSupplier" object="simaSupplierObj"></selectivity>
									</div>
								</div>
							</div>
							<div class="col-sm-3">
								<div class="form-group">
									<label class="col-md-5 control-label">Danaos Supplier
							    	</label>
								<!-- </div> -->
									<div class="col-sm-7">
										<selectivity  list="danaosSupplierList" property="danaosMappingData.danaosSupplier" id="danaosSupplierName" object="danaosSupplierObj"></selectivity>
									</div>
								</div>
							</div>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="form-actions">
									<button class="btn btn-success" type="submit" ng-click="submitAC(danaosMappingForm)">
										MAP ACCOUNT
									</button>
								</div>
							</div>
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="form-actions">
									<button class="btn btn-success" type="submit" ng-click="submitSup(danaosMappingForm)">
										MAP SUPPLIER
									</button>
							</div>
						</div>
					</div>
				</div>
    
    <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">
            <div class="content">
              <div class="form-actions">
           <div class="row">
            <div class="col-md-12">             
             <button class="btn btn-danger" type="reset"
              class="btn btn-success" ng-click="cancel()">
              <i class="fa fa-close"></i> Cancel
             </button>
            </div>
           </div>
          </div><!-- /form-actions -->
         </div>
        </div>
       </div>
			</form>
	</div>
  </div>
  </div>