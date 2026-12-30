<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" >
    <div class="row book-widget-row">
<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel <span style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="vesselist" property="ediBean.vessel" name="vessel"
										object="vessel"></selectivity>


								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage <span style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="ediBean.voyage" name="voyage"
										object="voyage"></selectivity>
								</div>

							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL <span style="color: red;">*</span></label>
								<div class="col-md-7">
									<selectivity list="voyagePolList"
										property="ediBean.pol" name="pol"></selectivity>
								</div>

							</div>
						</fieldset>
					</div>
				</div>
     <div class="col-sm-12 col-md-6 col-lg-6">
     </div>
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
     
       <div class="form-group">
        <label class="col-md-4 control-label">FILE</label>
        <div class="col-md-6">
         <input type="file" class="form-control btn-primary" name="excelfile"
          onchange="angular.element(this).scope().uploadFile(this)" accept=".edi,.txt" />
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="text-center">
     <div class="row ">
      <div class="col-md-12 ">
      
       <button class="btn btn-primary" type="button" ng-click="uploadFileUpload()" tooltip="Import">
        Export Excel
       </button>
       <a id="tbPdfExport" stype="display:none" href="filePath/Bapliefile.xls" download="Bapliefile.xls"></a>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>
