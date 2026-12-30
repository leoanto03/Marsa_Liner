<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
 <%--  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Sales </a>
    </li>
    <li>
     <a>Reports</a>
    </li>
    <li>
    Freight Report
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form class="form-horizontal" >
    <div class="row book-widget-row">
    <input type="hidden" value="${form_code}" id="form_code_id">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
        <div class="form-group">
        <label class="col-md-5 control-label">Vessel</label>
        <div class="col-md-7">
            <!--  <selectivity list="vesselList" property="freightReport.vessel" id="vessel_id" ng-model="freightReport.vessel" name="vessel_id" ></selectivity> -->

									<select id="ves_id" multiple="multiple" name="vessel" 
									ng-model="freightReport.vesselli" ng-options="option.text for option in  vesselList">
										<option data-ng-repeat="option in vesselList"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.vessel}}"></option>
									</select>


								</div>
       </div>
          <div class="form-group">
        <label class="col-md-5 control-label">Voyage</label>
        <div class="col-md-7">
             <!-- <selectivity list="voyageList" property="freightReport.voyage" id="voyage_id" ng-model="freightReport.voyage" name="voyage_id" ></selectivity> -->

									<!-- <select ng-model="freightReport.voyageli" multiple="multiple"
										id="voy_id" name="voyage"
										ng-options="option.text for option in lVoyageListNew"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in lVoyageListNew"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.voyage}}"></option>
									</select> -->
									
									<select id="voy_id" multiple="multiple" name="voyage"
													ng-model="freightReport.voyageli"
													ng-options="option.text for option in lVoyageListNew"
													data-dropdownmultiselect>
													<option data-ng-repeat="option in lVoyageListNew"
														value="{{getpolId(option)}}"
														data-ng-bind-template="{{option.voyage}}"></option>
												</select>

								</div>
       </div>
       
       <div class="form-group">
        <label class="col-md-5 control-label">Customer</label>
        <div class="col-md-7">
             <selectivity list="mlomaster" property="freightReport.mloshtname" id="mlo_id" ng-model="freightReport.mloshtname" name="mlo_id" ></selectivity>
          
       
        </div>
       </div>
  
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">POL</label>
        <div class="col-md-7">
        <selectivity property="freightReport.pol" id="pol_id" ng-model="freightReport.pol" name="pol_id" ></selectivity>
        
     
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">POD</label>
        <div class="col-md-7">
          <selectivity multiple="multiple" property="freightReport.pod" id=pod_id" ng-model="freightReport.pol" name="pod_id" ></selectivity>
        
     
     
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Sector</label>
        <div class="col-md-7">
<!--           <selectivity list="sectorList" property="freightReport.sector" id="sector" ng-model="freightReport.sector" name="sector" ></selectivity>
 -->      
           <select ng-model="freightReport.sectorli" multiple="multiple" id="sec_id"name="sector" 
           ng-options="option.id as option.text for option in lsectorList" data-dropdownmultiselect>
           <option data-ng-repeat="option in lsectorList"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.sector}}"></option>
           </select>
           	
          
        </div>
       </div>
							<div class="form-group">
								<label class="col-md-5 control-label"> </label>
								<div class="col-md-6">
									<div class="input-group" id="active">
										<label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="freightReport.invQuotes">
											<i></i>
										</label> <label class="control-label">Invoiced Quotes </label>
									</div>
								</div>
							</div>
						</fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Valid From </label>
        <div class="col-md-6 inputGroupContainer">
         <div class="input-group input-append date" id="validFromDate">
          <input type="text" class="form-control " name="validFrom" id="validFrom" ng-model="freightReport.validFrom" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Valid To </label>
        <div class="col-md-6 inputGroupContainer">
         <div class="input-group input-append date" id="validToDate">
          <input type="text" class="form-control " name="validTo" id="validTo" ng-model="freightReport.validTo" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Quotation Type</label>
        <div class="col-md-7">
          <selectivity list="quotationTypeList" property="freightReport.quotationtype" id="quotationtype" ng-model="freightReport.quotationtype" name="quotationtype" ></selectivity>
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div ng-if="messageHeaderList.length > 0">
     <div>
      <header id="btntoggle" data-role="heading" class="btn btn-default col-sm-12 col-md-12 col-lg-12" data-ng-click="isCollapsed = !isCollapsed">
       <div class="row">
        <a>Report Header</a>
       </div>
      </header>
      <div data-role="content" class="form-horizontal" data-collapse="isCollapsed">
       <ul class="dragList row list-unstyled">
        <li data-ng-repeat="column in messageHeaderList" class="col-sm-3 col-md-3 col-lg-3">
         <div class="row" data-ng-drag="column.isDraggable" data-ng-drop="column.isDraggable" data-ng-drop-success="onDropComplete($index, $data,$event)"
          data-ng-drag-data="column" style="width: 100%">
          <label class="control-label col-md-8">{{column.title}} :</label>
          <div class="col-md-4">
           <label class="i-checks m-b-none checkbox">
            <input type="checkbox" data-ng-click="getSelectedColumn(column)" data-ng-model="column.visible" data-ng-disabled="column.isDefault" />
            <i></i>
           </label>
          </div>
         </div>
        </li>
        <li class="col-md-3 col-sm-3 col-lg-3 last-child" data-ng-drop="true" data-ng-drop-success="onDropComplete($index, $data,$event)">
         <div class="row">
          <div class="col-md-4">
           <label class="i-checks m-b-none checkbox"> </label>
          </div>
         </div>
        </li>
       </ul>
      </div>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12 ">
       <security:authorize access="hasRole('${form_code}_${search}')">
       <button class="btn btn-success" type="button" tooltip="Search" ng-click="search(freightReport)">
        <i class="fa fa-search"></i>
        Search
       </button>
       </security:authorize>
       
       <button class="btn btn-info" type="button" class="btn btn-success" tooltip="Reset" ng-click="reset()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
        <security:authorize access="hasRole('${form_code}_${export}')">
       <button class="btn btn-primary" type="button" class="btn btn-success" ng-click="exportData(qtyrate)">
        <i class="fa fa-export"></i>
        Export Excel
       </button>
       </security:authorize>
     <div class="excel"></div>
     <a id="tbPdfExport" stype="display:none" href="filePath/FreightReport.xlsx" download="FreightReport.xlsx"></a>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div><div  class="LoadingIndicator" style="display:none;">
  <div id="loading-bar-spinner">
  <div class="cg-busy-default-sign">
  <div class="cg-busy-default-spinner">
  <div class="bar1"></div>
  <div class="bar2"></div>
  <div class="bar3"></div>
  <div class="bar4"></div>
  <div class="bar5"></div>
  <div class="bar6"></div>
  <div class="bar7"></div>
  <div class="bar8"></div>
  <div class="bar9"></div>
  <div class="bar10"></div>
  <div class="bar11"></div>
  <div class="bar12"></div>
  </div><div class="cg-busy-default-text ng-binding">Loading...</div></div></div>
  </div>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Freight Report</a>
    </li>
   </ol>
  </div>
  <div class="panel-body " st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_7 text-center" data-ng-repeat="column in messageHeaderList " data-ng-class={hide:(!column.visible)} rowspan={{column.rowspan}}
        colspan={{column.colspan}}>{{column.title}}</th>
      </tr>
      <tr>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('D20'))} >Rate</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('D20'))} >Qty</th>
      <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('D40'))} >Rate</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('D40'))} >Qty</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('D45'))} >Rate</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('D45'))} >Qty</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('M20'))} >Rate</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('M20'))} >Qty</th>
        <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('M40'))} >Rate</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('M40'))} >Qty</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('M45'))} >Qty</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('M45'))} >Rate</th>
        <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('R20'))} >Qty</th>       
      <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('R20'))} >Rate</th>       
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('R40'))} >Qty</th>       
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('R40'))} >Rate</th>       
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('RI20'))} >Qty</th>       
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('RI20'))} >Rate</th>
           <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('RI40'))} >Qty</th>       
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('RI40'))} >Rate</th>
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('OOG20'))} >Qty</th>       
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('OOG20'))} >Rate</th>
        <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('OOG40'))} >Qty</th>       
       <th class="width_7 text-center" st-sort="" data-ng-class={hide:(!visiablefun('OOG40'))} >Rate</th>
       
      </tr>
     </thead>
     <tbody ng-repeat="objTranslationItem in displayedCollection" ng-if="displayedCollection.length>0">
      <tr>
       <td ng-repeat="column in messageHeaderList" ng-switch on="column.title" rowspan={{column.rowspan}} colspan={{column.colspan}} data-ng-class={hide:(!column.visible)}>
        <table style="width: 100%">
         <tr>
         <td class="width_10" ng-switch-when="Voyage">{{objTranslationItem.voyage}}</td>
          <td class="width_10" ng-switch-when="Customer">{{objTranslationItem.mloshortname}}</td>
          <td class="width_10" ng-switch-when="Quotation">{{objTranslationItem.quotationNo}}</td>
          <td class="width_15" ng-switch-when="Invoice">{{objTranslationItem.invoice}}</td>          
          <td class="width_10" ng-switch-when="Invoice DT">{{objTranslationItem.invoicedt}}</td>
          <td class="width_10" ng-switch-when="Invoice Amount">{{objTranslationItem.amount}}</td>
             <td class="width_15" ng-switch-when="POL">{{objTranslationItem.pol}}</td>
          <td class="width_10" ng-switch-when="POD">{{objTranslationItem.pod}}</td>
          <td class="width_15" ng-switch-when="Sector">{{objTranslationItem.sector}}</td>
          <td class="width_15" ng-switch-when="Quotation Type">{{objTranslationItem.quotationtype}}</td>
          <td class="width_10" ng-switch-when="D20">{{objTranslationItem.d20rate}}</td>
          <td class="width_10" ng-switch-when="D20">{{objTranslationItem.d20qty}}</td>
          <td class="width_10" ng-switch-when="D40">{{objTranslationItem.d40rate}}</td>
          <td class="width_10" ng-switch-when="D40">{{objTranslationItem.d40qty}}</td>
           <td class="width_10" ng-switch-when="D45">{{objTranslationItem.d45rate}}</td>
          <td class="width_10" ng-switch-when="D45">{{objTranslationItem.d45qty}}</td>
           <td class="width_10" ng-switch-when="M20">{{objTranslationItem.m20rate}}</td>
          <td class="width_10" ng-switch-when="M20">{{objTranslationItem.m20qty}}</td>
          <td class="width_10" ng-switch-when="M40">{{objTranslationItem.m40rate}}</td>
          <td class="width_10" ng-switch-when="M40">{{objTranslationItem.m40qty}}</td>
           <td class="width_10" ng-switch-when="M45">{{objTranslationItem.m45rate}}</td>
          <td class="width_10" ng-switch-when="M45">{{objTranslationItem.m45qty}}</td>      
          
           <td class="width_10" ng-switch-when="R20">{{objTranslationItem.r20rate}}</td>
          <td class="width_10" ng-switch-when="R20">{{objTranslationItem.r20qty}}</td>
           <td class="width_10" ng-switch-when="R40">{{objTranslationItem.r40rate}}</td>
          <td class="width_10" ng-switch-when="R40">{{objTranslationItem.r40qty}}</td>
           <td class="width_10" ng-switch-when="RI20">{{objTranslationItem.ri20rate}}</td>
          <td class="width_10" ng-switch-when="RI20">{{objTranslationItem.ri20qty}}</td>
           <td class="width_10" ng-switch-when="RI40">{{objTranslationItem.ri40rate}}</td>
          <td class="width_10" ng-switch-when="RI40">{{objTranslationItem.ri40qty}}</td>
            <td class="width_10" ng-switch-when="OOG20">{{objTranslationItem.oog20rate}}</td>
          <td class="width_10" ng-switch-when="OOG20">{{objTranslationItem.oog20qty}}</td>
           <td class="width_10" ng-switch-when="OOG40">{{objTranslationItem.oog40rate}}</td>
          <td class="width_10" ng-switch-when="OOG40">{{objTranslationItem.oog40qty}}</td>
          <td class="width_10" ng-switch-when="BOUND">{{objTranslationItem.bound}}</td>
         </tr>
        </table>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
 </div>
</div>