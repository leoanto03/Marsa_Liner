<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
th.searchClass {
padding-right: 2px !important; 
    padding-left: 2px   !important;
    
   /*  style="padding-left: 2px;padding-right: 2px;"> */
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form " >
	<%@include file="/views/layout/panel-header-form.jsp"%>
	  <input type="hidden" value="${form_code}" id="form_code_id">
   <div class="panel-body">
  		<form name="platsPriceForm" method="post" class="form-horizontal" novalidate>
				<div class="col-sm-12">
					<fieldset>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label"> Year</label>
							<div class="col-md-7 control-label">
								<select class="form-control input-sm"
									ng-model="platsData.finYear"
									ng-options="yr.id as yr.text for yr in finYearList"
									name="FinYear" friendly-name="FinYear" validation="required">
									<option value="">Select</option>
								</select>
							</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Platts Date </label>
							<div class="col-md-7 control-label">
								<ng-bs3-datepicker data-ng-model="platsData.platsDate"  id="platsDate" name="platsDate"   friendly-name= "plats Date"  validation="required"    />
							</div>
						</div>
						<div class="form-group col-md-5 col-lg-4">
							<label class="col-md-5 control-label">Platts Port </label>
							<div class="col-md-7 control-label">
								<div class="input-group">														 
									<input type="text" class="form-control input-sm" id="txtPlatsPort" name="Plats Port"  
									ng-model="platsData.port"  validation="required" friendly-name="Plats Port" 												
										typeahead="ac.id as ac.text for ac in portList| filter:$viewValue |limitTo:10"  
										typeahead-min-length='1' typeahead-input-formatter="fetchSelectedportList($model,platsData)" />	
									<span class="input-group-addon add-on input-sm"
										ng-click="addPlatsPort(platsData.port)"> <span
										class="fa fa-plus"></span>
									</span>
								</div>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12">
					<fieldset>
						<table class="table  table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr>
									<th class="width_6" style="padding-left: 152px;">IFO 380 CST</th>
									<th class="width_6" style="padding-left: 126px;">IFO 180 CST</th>
									<th class="width_6" style="padding-left: 100px;">MGO</th>
									<th class="width_6" style="padding-left: 100px;" >MDO</th>
								</tr>
							</thead>
							<tbody>
								
								<tr>
									<td>	
										<label class="col-md-4 input-sm text-right">Low</label>
										<div class="col-md-8">
											<input type="text" class="form-control input-sm text-right"  
										 id="lowIfo" 	ng-model="platsData.lowIfo"  name="lowIfo"  friendly-name="low Ifo 380" validation="required"  	ng-keyup="calculateMean380(platsData.lowIfo,platsData.highIfo)" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"  style="padding-left: 24px; width: 183px;"/>
										</div>
									</td>
									<td>
										<div class="col-md-12" style="padding-left: 70px;">
											<input type="text" class="form-control input-sm text-right"   id="lowIf"  ng-model="platsData.lowIf" 
											name="lowIf"  friendly-name="low Ifo 180"   	ng-keyup="calculateMean180(platsData.lowIf,platsData.highIf)" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" style="width: 180px;"/>
										</div>
									</td>
									<td>
										<div class="col-md-12">
											<input type="text" class="form-control input-sm text-right"   id="lowMgo" ng-model="platsData.lowMgo"  
											 name="lowMgo"  friendly-name="low MGO" validation="required"  ng-keyup="calculateMeanMgo(platsData.lowMgo,platsData.highMgo)" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" style="padding-left: 120px;"/>
										</div>
									</td>
									<td>
										<div class="col-md-12" style=" padding-right: 31px; width: 218px;">
											<input type="text" class="form-control input-sm text-right"   id="lowMdo"  ng-model="platsData.lowMdo"  
											name="lowMdo"  friendly-name="low MDO"   ng-keyup="calculateMeanMdo(platsData.lowMdo,platsData.highMdo)" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"/>
										</div>
									</td>
								</tr>
								<tr>
									<td>	
										<label class="col-md-4 input-sm text-right">High</label>
										<div class="col-md-8">
											<input type="text" class="form-control input-sm text-right"  id="highIfo"  ng-model="platsData.highIfo" 
								  			name="highIfo"   friendly-name="High Ifo 380" validation="required" 	ng-keyup="calculateMean380(platsData.lowIfo,platsData.highIfo)" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"  style="padding-left: 24px; width: 183px;"/>
										</div>
									</td>
									<td>
										<div class="col-md-12" style="padding-left: 70px;">
											<input type="text" class="form-control input-sm text-right" id="highIf"  ng-model="platsData.highIf" 
								 			 name="highIf"   friendly-name="High Ifo 180"  ng-keyup="calculateMean180(platsData.lowIf,platsData.highIf)" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" style="width: 180px;"/>
										</div>
									</td>
									<td>
										<div class="col-md-12">
											<input type="text" class="form-control input-sm text-right" id="highMgo"  ng-model="platsData.highMgo" 
											  name="highMgo"   friendly-name="High MGO" validation="required" ng-keyup="calculateMeanMgo(platsData.lowMgo,platsData.highMgo)" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" style="padding-left: 120px;"/> 
										</div>
									</td>
									<td>
										<div class="col-md-12" style=" padding-right: 31px; width: 218px;">
											<input type="text" class="form-control input-sm text-right" id="highMdo"  ng-model="platsData.highMdo" 
								  			name="highMdo"   friendly-name="High MDO"   ng-keyup="calculateMeanMdo(platsData.lowMdo,platsData.highMdo)" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"/>
										</div>
									</td>
								</tr>
								<tr>
									<td>	
										<label class="col-md-4 input-sm text-right">Mean</label>
										<div class="col-md-8">
											 
											<input type="text" class="form-control input-sm text-right" id="meanIfo"  	ng-model="platsData.meanIfo" 
													name="meanIfo"  friendly-name="mean Ifo 380" validation="required"  ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"  style="padding-left: 24px; width: 183px;"/>
										</div>
									</td>
									<td>
									<div class="col-md-12" style="padding-left: 70px;">
										<input type="text" class="form-control input-sm text-right" id="meanIf"  	ng-model="platsData.meanIf" 
											name="meanIf"   friendly-name="mean Ifo 180"      ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" style="width: 180px;"/>
									</div>
									</td>
									<td>
									<div class="col-md-12">
										<input type="text" class="form-control input-sm text-right" id="meanMgo"  	ng-model="platsData.meanMgo" 
											name="meanMgo"  friendly-name="mean MGO" validation="required"  ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" style="padding-left: 120px;"/>
									</div>
									</td>
									<td>
									<div class="col-md-12" style=" padding-right: 31px; width: 218px;">
										<input type="text" class="form-control input-sm text-right" id="meanMdo"  	ng-model="platsData.meanMdo" 
											  name="meanMdo"  friendly-name="mean MDO"    ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"/>
									</div>
									</td>
								</tr>
							</tbody>
						</table>
					</fieldset>
				</div>		
						     	<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-5">From Date
             						</label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="tb_fromDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="platsData.fromDate" name="fromDate" id="fromDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div>
								</fieldset>
							</div>
							
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
             							<label for="inputPassword" class="control-label col-md-5">To Date
             							</label>
            								<div class="col-md-7">
             									<div class="input-group input-append date" id="tb_toDate">
                									<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									ng-model="platsData.toDate" name="toDate" id="toDate">
		           									 <span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
        									     </div>
            								</div>
           							</div>
           					</fieldset>
						</div> 
	
				<div class="form-actions">
				 <div class="row">
			      <div class="col-md-4 pull-right">
			             
			       <button ng-if="!isUpdate" class="btn btn-success" type="button" ng-click="save(platsPriceForm,platsData)">
			        <i class="fa fa-save"></i>
			        Save
			       </button>
			       <button ng-if="isUpdate" class="btn btn-success" type="button" ng-click="update(platsPriceForm,platsData)">
			        <i class="fa fa-save"></i>
			        Update
			       </button>
			            
			       <button class="btn btn-danger" type="button" ng-click="cancel()">
			        <i class="fa fa-undo"></i>
			        Clear
			       </button>       
			      </div>
			     </div>
			     <div class="row">
			      
			      <div class="col-md-12 pull-center">
			          <button class="btn btn-success" type="button" ng-click="search(platsData)">
			        <i class="fa fa-mail"></i>
			        Search
			       </button>    
			       <button class="btn btn-success" type="button" ng-click="sendmail(platsData)">
			        <i class="fa fa-mail"></i>
			        Send Mail
			       </button>      
			         <button class="btn btn-success" type="button" ng-click="Export(platsData)">
			        <i class="fa fa-mail"></i>
			        Export Excel
			       </button>  
			              <a id="XLExport" style="display:none" href={{platsData.filePath}} download={{platsData.fileName}}></a>
			       
                   <a id="tbExcelExport" style="display:none" href="filePath/PlattsPrice.xlsx" download="PlattsPrice.xlsx"></a>
			        <button class="btn btn-success" type="button" ng-click="fileUpload(platsData)">
			        <i class="fa fa-upload"></i>
			        File Upload
			       </button>
			        <a id="tbPPdfExport" stype="display:none" href="assets/docs/PlattsPriceupload_Sample.xlsx" download="PlattsPriceupload_Sample.xlsx"></a>    
			      </div>
			     </div>
			    </div>
	 
	
	
	  <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
    <div   class=" col-sm-12 col-md-12 col-lg-12">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <header id="btntoggle" data-role="heading" class="btn btn-default col-sm-12 col-md-12 col-lg-12" data-ng-click="isCollapsed = !isCollapsed">
       <div class="row">
        <a>Report Header</a>
       </div>
      </header>
      <div data-role="content" class="col-sm-12 col-md-12 col-lg-12 form-horizontal border-color" data-collapse="isCollapsed"  >
       <ul class="dragList row list-unstyled">
      <!--  <li class="col-md-3 col-sm-3 col-lg-3" >
              <div class="row" style="width: 100%" >
              <label  class="control-label col-md-9" >SELECT ALL :</label> 
           <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
            <input type="checkbox"  data-ng-click="selectAll(selectall)" 
                 data-ng-model="selectall" /><i></i> 
            </label>
           </div>
           </div>
         </li> -->
         
        <li  class="col-sm-3 col-md-3 col-lg-3">
         <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">year :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="finYear"/> 
            <i></i>
           </label>
          </div>
         </div>
         </li>
         
         <li  class="col-sm-3 col-md-3 col-lg-3">
         <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">Date :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="platsDate"/> 
            <i></i>
           </label>
          </div>
         </div>
         </li>
         
      
          <li  class="col-sm-3 col-md-3 col-lg-3">
           <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">Port :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="port"/> 
            <i></i>
           </label>
          </div>
         </div>
          </li>
           <li  class="col-sm-3 col-md-3 col-lg-3">
          <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">L IFO 380 :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="lowIfo"/> 
            <i></i>
           </label>
          </div>
         </div>
          </li>
          <li  class="col-sm-3 col-md-3 col-lg-3">
           <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">H IFO 380 :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="highIfo"/> 
            <i></i>
           </label>
          </div>
         </div>
          </li>
          <li  class="col-sm-3 col-md-3 col-lg-3">
          <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">M IFO 380 :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="meanIfo"/> 
            <i></i>
           </label>
          </div>
         </div>
          </li>
          <li  class="col-sm-3 col-md-3 col-lg-3">
            <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">L IFO 180 :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="lowIf"/> 
            <i></i>
           </label>
          </div>
         </div>
          </li>
          <li  class="col-sm-3 col-md-3 col-lg-3">
           <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">H IFO 180 :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="highIf"/> 
            <i></i>
           </label>
          </div>
         </div>
          </li>
          <li  class="col-sm-3 col-md-3 col-lg-3">
           <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">M IFO 180 :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="meanIf"/> 
            <i></i>
           </label>
          </div>
         </div>
          </li>
          <li  class="col-sm-3 col-md-3 col-lg-3">
            <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">L MGO :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="lowMgo"/> 
            <i></i>
           </label>
          </div>
         </div>
          </li>
          <li  class="col-sm-3 col-md-3 col-lg-3">
         <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">H MGO :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="highMgo"/> 
            <i></i>
           </label>
          </div>
         </div>
          </li>
          <li  class="col-sm-3 col-md-3 col-lg-3">
         <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">M MGO :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="meanMgo"/> 
            <i></i>
           </label>
          </div>
         </div>
          </li>
          <li  class="col-sm-3 col-md-3 col-lg-3">
           <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">L MDO :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="lowMdo"/> 
            <i></i>
           </label>
          </div>
         </div>
          </li>
          <li  class="col-sm-3 col-md-3 col-lg-3">
          <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">H MDO :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="highMdo"/> 
            <i></i>
           </label>
          </div>
         </div>
          </li>
          <li  class="col-sm-3 col-md-3 col-lg-3">
           <div class="row"   style="width: 100%">
          <label class="control-label col-md-9">M MDO :</label>
          <div class="col-md-3">
           <label class="i-checks m-b-none checkbox">
              <input type="checkbox" ng-model="meanMdo"/> 
            <i></i>
           </label>
          </div>
         </div>
          </li>
       </ul>
       </div>
     </div>
    </div>    
   </fieldset>
   </div>  
	  <div class="col-sm-12 col-md-12 col-lg-12">
   <div class="table-responsive " style="border: 0px solid red" st-table="displayedCollection" st-safe-src="rowCollection">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border: 0px solid Red">
     <thead class="dataTables-Main-Head">
      <tr> 
      
       <th class="sorting width_6" st-sort="plattsPriceRefId" ng-show="plattsPriceRefId"> ID</th>
       <th class="sorting width_6" st-sort="finYear" ng-show="finYear">  Year</th>
       <th class="sorting width_8" st-sort="platsDate"  ng-show="platsDate"> date</th>
        <th class="sorting width_6" st-sort="port" ng-show="port">Port</th>
         <th class="sorting width_6" st-sort="lowIfo" ng-show="lowIfo">L IFO 380</th>
          <th class="sorting width_6" st-sort="highIfo" ng-show="highIfo">H IFO 380</th>
       <th class="sorting width_6" st-sort="meanIfo" ng-show="meanIfo">M IFO 380</th>
         <th class="sorting width_6" st-sort="lowIf" ng-show="lowIf">L IFO 180</th>
         <th class="sorting width_6" st-sort="highIf" ng-show="highIf">H IFO 180</th>
       <th class="sorting width_6" st-sort="meanIf" ng-show="meanIf">M IFO 180</th>
        <th class="sorting width_6" st-sort="lowMgo" ng-show="lowMgo">L MGO</th>
        <th class="sorting width_6" st-sort="highMgo" ng-show="highMgo">H MGO</th>
       <th class="sorting width_6" st-sort="meanMgo"  ng-show="meanMgo">M MGO</th>
        <th class="sorting width_6" st-sort="lowMdo"  ng-show="lowMdo">L MDO</th>
           <th class="sorting width_6" st-sort="highMdo"  ng-show="highMdo">H MDO</th>
           <th class="sorting width_6" st-sort="meanMdo"  ng-show="meanMdo">M MDO</th>
        <th class="width_6">Action</th>
      </tr>
      
      <tr>
        <!-- <th></th>  -->
        <th class="searchClass" ng-show="plattsPriceRefId">
         <input  st-search="plattsPriceRefId" placeholder="ID" class="input-sm form-control" type="search"  />
        </th>
        <th class="searchClass "   ng-show="finYear">
         <input st-search="finYear" placeholder="Year" class="input-sm form-control" type="search" />
        </th>
        <th class="searchClass " ng-show="platsDate">
         <input  st-search="platsDate" placeholder="Date" class="input-sm form-control" type="search" />
        </th>
        <th class="searchClass" ng-show="port">
         <input  st-search="port" placeholder="Port" class="input-sm form-control" type="search" />
        </th>
        <th class="searchClass" ng-show="lowIfo">
         <input  st-search="lowIfo" placeholder="L IFO 380" class="input-sm form-control" type="search" />
        </th>
         <th class="searchClass" ng-show="highIfo" >
         <input  st-search="highIfo" placeholder="H IFO 380" class="input-sm form-control" type="search" />
        </th>
        <th class="searchClass" ng-show="meanIfo">
         <input  st-search="meanIfo" placeholder="M IFO 380" class="input-sm form-control" type="search" />
        </th>
         <th class="searchClass"  ng-show="lowIf">
         <input  st-search="lowIf" placeholder="L IFO 180" class="input-sm form-control" type="search" />
        </th>
         <th class="searchClass" ng-show="highIf">
         <input  st-search="highIf" placeholder="H IFO 180" class="input-sm form-control" type="search" />
        </th>
        <th class="searchClass" ng-show="meanIf">
         <input  st-search="meanIf" placeholder="M IFO 180" class="input-sm form-control" type="search" />
        </th>
         <th class="searchClass" ng-show="lowMgo">
         <input  st-search="lowMgo" placeholder="L MGO" class="input-sm form-control" type="search" />
        </th>
        <th class="searchClass" ng-show="highMgo">
         <input  st-search="highMgo" placeholder="H MGO" class="input-sm form-control" type="search" />
        </th>
        <th class="searchClass" ng-show="meanMgo">
         <input  st-search="meanMgo" placeholder="M MGO" class="input-sm form-control" type="search" />
        </th>
          <th class="searchClass" ng-show="lowMdo">
         <input   st-search="lowMdo" placeholder="L MDO" class="input-sm form-control" type="search"  />
        </th>
         <th class="searchClass" ng-show="highMdo">
         <input  st-search="highMdo" placeholder="H MDO" class="input-sm form-control" type="search" />
        </th>
        <th class="searchClass" ng-show="meanMdo">
         <input   st-search="meanMdo" placeholder="M MDO" class="input-sm form-control" type="search" />
        </th>
       
        <th></th>
       </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
        <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">

							<td class="width_6" data-ng-bind="objItem.plattsPriceRefId"  ng-show="plattsPriceRefId"></td>
							<td class="width_6" data-ng-bind="objItem.finYear"  ng-show="finYear"></td>
							<td class="width_6" data-ng-bind="objItem.platsDate" ng-show="platsDate"></td>
							<td class="width_6" data-ng-bind="objItem.port" ng-show="port"></td>
							<td class="width_6" data-ng-bind="objItem.lowIfo | number :2" ng-show="lowIfo"></td>
							<td class="width_6" data-ng-bind="objItem.highIfo | number :2" ng-show="highIfo"></td>
							<td class="width_6" data-ng-bind="objItem.meanIfo | number :2" ng-show="meanIfo"></td>
							<td class="width_6" data-ng-bind="objItem.lowIf | number :2"  ng-show="lowIf"></td>
							<td class="width_6" data-ng-bind="objItem.highIf | number :2" ng-show="highIf"></td>
							<td class="width_6  " data-ng-bind="objItem.meanIf | number :2" ng-show="meanIf"></td>
							<td class="width_6" data-ng-bind="objItem.lowMgo | number :2" ng-show="lowMgo"></td>
							<td class="width_6" data-ng-bind="objItem.highMgo | number :2" ng-show="highMgo"></td>
							<td class="width_6  " data-ng-bind="objItem.meanMgo | number :2" ng-show="meanMgo"></td>
							<td class="width_6" data-ng-bind="objItem.lowMdo | number :2"  ng-show="lowMdo"></td>
							<td class="width_6" data-ng-bind="objItem.highMdo | number :2" ng-show="highMdo"></td>
							<td class="width_10  " data-ng-bind="objItem.meanMdo | number :2" ng-show="meanMdo"></td>
							<td class="td-actions width_5 text-left">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objItem.plattsPriceRefId)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa  fa-trash-o text-danger text" data-ng-click="deleteRow(objItem.plattsPriceRefId)"></i>
         </span>
        </security:authorize>
       </td>
      </tr>  
     </tbody>
    </table>
   </div>
   </div>
     <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
   </form>  
 </div>
</div>
</div>
<script type="text/ng-template" id="fileUpload">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
<a ng-click="downloadFile()">Download sample file </a>
   <button class="btn btn-info" type="button" ng-click="fileupload()">Upload</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>