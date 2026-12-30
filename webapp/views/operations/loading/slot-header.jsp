<form class="" name="slotHeader" role="form">
         <div class="row m-t-sm">
   <div class="col-sm-12 col-md-4 col-lg-4">
          <fieldset>
           <div class="form-group">
            <label class="col-md-5 control-label  vessel-text">Vessel</label>
            <div class="col-md-7">
	            <div id="vessel_select" class="selectivity-input example-input selectivity-slot vessel_sel">
				<div class="selectivity-single-select">
				<input type="text" class="selectivity-single-select-input">
				<div class="selectivity-single-result-container">
				<div class="selectivity-placeholder"></div>
				</div><i class="fa fa-sort-desc selectivity-caret"></i>
				</div>
				</div>
            </div>

           </div>
           <div class="form-group">
            <label class="col-md-5 control-label">POL</label>
            <div class="col-md-7">
             <!-- <select id="pol_autocomplete" class="form-control input-sm" nd-model="objPolData.portIsoCode" ng-options="polObj.portIsoCode as polObj.portIsoCode for polObj in polList track by polObj.portIsoCode"> -->
             <div id="pol_select" class="selectivity-input example-input selectivity-slot pol_sel">
				<div class="selectivity-single-select">
				<input type="text" class="selectivity-single-select-input">
				<div class="selectivity-single-result-container">
				<div class="selectivity-placeholder"></div>
				</div><i class="fa fa-sort-desc selectivity-caret"></i>
				</div>
				</div>
            </div>
           </div>
           <div class="form-group">
            <label class="col-md-5 control-label">Mlo Short Name</label>
            <div class="col-md-7 inputGroupContainer">
             <input type="text" class="form-control input-sm">
            </div>
           </div>
          </fieldset>
         </div>
         <div class="col-sm-12 col-md-4 col-lg-4">
          <fieldset>
          <div class="form-group hidden-group">
            <label class="col-md-5 control-label"></label>
           </div>
           <div class="form-group">
            <label class="col-md-5 control-label">POL SEQ NO</label>
            <div class="col-md-7">
            <!--  <select class="form-control input-sm"><option value="SIMA PRIDE">Select Seq No</option></select> -->
             <div id="pol_seq_select" class="selectivity-input example-input selectivity-slot pol_seq_sel">
				<div class="selectivity-single-select">
				<input type="text" class="selectivity-single-select-input">
				<div class="selectivity-single-result-container">
				<div class="selectivity-placeholder"></div>
				</div><i class="fa fa-sort-desc selectivity-caret"></i>
				</div>
				</div>
            </div>
           </div>

          </fieldset>
         </div>
         <div class="col-sm-12 col-md-4 col-lg-4">
          <fieldset>
           <div class="form-group">
            <label class="col-md-5 control-label">VOYAGE</label>
            <div class="col-md-7">
            <!--  <select id="voyage_autocomplete" class="form-control input-sm" ng-model="objVoyageData.voyageId"
              ng-options="voyagelObj.voyageCode as voyagelObj.voyageCode for voyagelObj in voyageList track by voyagelObj.voyageCode">
               <option value="SIMA PRIDE">Select Voyage</option></select>-->
              <div id="voyage_select" class="selectivity-input example-input selectivity-slot voyage_sel">
				<div class="selectivity-single-select">
				<input type="text" class="selectivity-single-select-input">
				<div class="selectivity-single-result-container">
				<div class="selectivity-placeholder"></div>
				</div><i class="fa fa-sort-desc selectivity-caret"></i>
				</div>
				</div>
            </div>
           </div>
           <div class="form-group">
            <label class="col-md-5 control-label">POD</label>
            <div class="col-md-7">
             <!-- <select class="form-control input-sm"><option value="SIMA PRIDE">Select POD</option></select> -->
              <div id="pod_select" class="selectivity-input example-input selectivity-slot pod_sel">
				<div class="selectivity-single-select">
				<input type="text" class="selectivity-single-select-input">
				<div class="selectivity-single-result-container">
				<div class="selectivity-placeholder"></div>
				</div><i class="fa fa-sort-desc selectivity-caret"></i>
				</div>
				</div>
            </div>
           </div>
           <div class="form-group">
            <label class="col-md-5 control-label">Container No</label>
            <div class="col-md-7 inputGroupContainer">
             <input type="text" class="form-control input-sm">
            </div>
           </div>
          </fieldset>
         </div>
   <div class="col-sm-12 col-sm-offset-4 m-b-sm">

	   <button type="button" class="btn btn-primary btn-sm">Search</button>
	   <button type="button" class="btn btn-primary btn-sm" data-ng-click="resetAll()">Reset</button>

	   <button id="button1" type="button" class="btn btn-primary btn-sm" ng-click="exportData()">Export To Excel</button>
	   <a id="tbPdfExport" stype="display:none" href="/assets/excelDocument/slotMessageDtl.xls" download="slotMessageDtl.xls"></a>
	   <button type="button" class="btn btn-primary btn-sm" ng-click="updateMlo()">Update Mlo</button>

	   <button type="button" class="btn btn-primary btn-sm">Update Fpod</button>
	   <button type="button" class="btn btn-primary btn-sm">File Upload</button>

   </div>

</div>

</form>