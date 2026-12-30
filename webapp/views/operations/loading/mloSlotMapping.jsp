<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style type="text/css">

.nav-justified>li, .nav-tabs.nav-justified>li{background-color:#3B8A8A;}
</style>
<div class="bg-light lter b-b wrapper-md">
 <div class="row">
  <div class="col-sm-12 col-xs-12 col-md-12">
  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
   <!-- <ol class="breadcrumb padding-left-0">
    <li>
     <a>Operations</a>
    </li>
    <li>
     <a>Loading</a>
    </li>
     <li>
     <a>Cust Slot Mapping</a>
    </li>
   </ol> -->
  </div>
 </div>
 </div>
</div>
<div class="wrapper-md">
 <div>
<tabset justified="true" class="tab-container">
          <tab heading="Cust Slot Mapping">
<div class="wrapper-md">
 <div class="panel panel-default">
  <div class="panel-heading font-bold">Cust Slot Mapping</div>
  <div class="panel-body">
   <form class="form-horizontal" name="mlotSlotMappingForm" role="form" ng-submit="save(objMloSlotMapping,mloSlotMappingList)" novalidate>
    <div class="row">
 	 <div> 
      <fieldset>
       <div class="form-group" >
							<label class="col-md-4 control-label">Cust Short Name </label>
							<div class="col-md-2">
         <selectivity list="mloList" property="objMloSlotMapping.mloCode" id="mlo_id" object="mloObj" disabled="false"></selectivity>
         </div>
       
							<label class="col-md-1 control-label">Slot </label>
							<div class="col-md-2">
          <selectivity list="slotList" property="objMloSlotMapping.slotCode" id="slot_id" object="slotObj" disabled="false"></selectivity>
       </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="row panel-body">
 <div align="center"> 
 <security:authorize access="hasRole('${form_code}_${view}')">
<button data-ng-click="viewMloSlotMapping()" class="btn btn-success" type="button">
                <i class=""></i> View</button></security:authorize>
                </div>
</div>
<div class="wrapper-md" ng-show="objMloSlotMapping.isShow">
 <div class="panel panel-default">
  <section widget-grid id="widget-grid">
   <div class="row ">
    <article class="col-sm-8 div-center">
     <div>
      <div class="panel-body jarvis-content " st-table="displayedCollection" st-safe-src="rowCollection">
       <div class="widget-body no-padding ">
        <div class="table-responsive ">
         <table class="table table-striped b-t b-light no-footer">
          <thead class="dataTables-Main-Head">
           <tr>
            <th class="width_1" align="center">
           
            </th>
            <th class="width_20 text-center" >Cust Short Name</th>
            <th class="width_20 text-center" >Slot</th>
            <th class="width_30 text-center" >Port Code</th>
            <th class="width_25 text-center">Cust ISO Code</th>
            <th class="width_5">Action</th>
           </tr>
          </thead>
          <tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="mloSlotMapDtl in mloSlotMappingList track by $index" class="mlo_slot_mapping_cls">
            <td class="width_1 text-center">
             <label class="i-checks m-b-none">
              <input type="checkbox" name="post[]" ng-model="mloSlotMapDtl.checked" class="bulk-delete">
              <i></i>
             </label>
            </td>
            <td class="text-center">
            <label >
            {{mloObj.text}}</label>
           
            </td>
            <td class="text-center">
            <label >
            {{slotObj.text}}</label>
           
            </td>
            <td class="">
           <!--  <label ng-show="!mloSlotMapDtl.isEdit" style="width: 100%">
            {{mloSlotMapDtl.portIsoCode}}</label>
        		  <div class="selectivity-input example-input selectivity-slot" ng-if="mloSlotMapDtl.isEdit"
        		  data-ng-model="mloSlotMapDtl.portIsoCode" hideon="mloSlotMapDtl.isEdit" style="width: 100%">
				<div class="selectivity-single-select">
				<input type="text" class="selectivity-single-select-input" data-ng-model="mloSlotMapDtl.portIsoCode">
				<div class="selectivity-single-result-container">
				<div class="selectivity-placeholder"></div>
				</div><i class="fa fa-sort-desc selectivity-caret"></i>
				</div>
				</div> -->
				<div class="col-md-12 div-center">
				    <selectivity list="portIsoCodeList" property="mloSlotMapDtl.portIsoCode" disabled="!mloSlotMapDtl.isEdit"></selectivity>
				    </div>
            </td>
            <td class="text-center">
            <div class="col-md-6" style="width: 100%">
         		<input type="text" class="form-control input-sm" name="mloSlotMapDtl.mloIsoCode"
        		  ng-model="mloSlotMapDtl.mloIsoCode" ng-disabled="!mloSlotMapDtl.isEdit">
      		  </div>
            </td>
            <td class="width_5 td-actions text-center">
             <span>
             <security:authorize access="hasRole('${form_code}_${modify}')">
              <i class="fa  fa-pencil text-success text" data-ng-click="editRow(mloSlotMapDtl);" ng-if="mloSlotMapDtl.flag=='E'"></i>
              </security:authorize>
              <i class="fa  fa-close text-danger-dker text" data-ng-click="cancelEdit(mloSlotMapDtl)" ng-if="mloSlotMapDtl.flag=='U'"></i>
             </span>
             <span>
              <security:authorize access="hasRole('${form_code}_${delete}')">
              <i class="fa fa-trash-o text-danger-dker text" data-ng-click="removeRow($index,mloSlotMapDtl,this);"></i>
              </security:authorize>
             </span>
            </td>
           </tr>
            </tbody>
         </table>
         <table class="table  odd table-hover ">
         <tfoot>
           <tr>
           	<td class="width_100">
           	<security:authorize access="hasRole('${form_code}_${add}')">
           		<button data-ng-click="addRow()" class="btn btn-primary" type="button">
                <i class="fa fa-plus"></i> Add Row</button>
                </security:authorize>
                <security:authorize access="hasRole('${form_code}_${delete}')">
                <button ng-click="deleteAll()" class="btn btn-danger" type="button">
                <i class="fa fa-trash-o"></i> Delete Row</button>
                </security:authorize>
           	</td>
           </tr>
           </tfoot>
         </table>
        </div>
       </div>
      </div>
     </div>
    </article>
   </div>
  </section>
 </div>
 <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
      <security:authorize access="hasRole('${form_code}_${add}')">
       <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success">
        <i class="fa fa-plus"></i>
        Save
       </button>
       </security:authorize>
       
       <!-- <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="cancel()">
        <i class="fa fa-close"></i>
        Cancel
       </button> -->
      </div>
     </div>
    </div>
</div>
 
</form>
</div></div></div></tab>
 <tab heading="Port Wise">
 <div class="wrapper-md">
 <div class="panel panel-default">
  <div class="panel-heading font-bold">Port wise</div>
  <div class="panel-body">
    <div class="row">
 	 <div> 
      <fieldset>
       <div class="form-group form-horizontal" >
   <!--      <label class="control-label port_iso_code_cls" style="float: left; width: 43%;display: none;" >
         Port Iso
        </label> -->
        <!--  <div class="port_iso_code_cls" style="float: left; width: 20%;text-align: left;padding-left: 10px;display: none;">
          <div id="port-iso-code-autocomplete" class="selectivity-input example-input selectivity-slot" data-ng-model="portIsoCode">
				<div class="selectivity-single-select">
				<input type="text" class="selectivity-single-select-input">
				<div class="selectivity-single-result-container">
				<div class="selectivity-placeholder"></div>
				</div><i class="fa fa-sort-desc selectivity-caret"></i>
				</div>
				</div>
			</div> -->
			<label class="col-md-5 control-label">Port Code </label>
							<div class="col-md-2">
         <selectivity list="portIsoCodeList" property="portIsoCode" ></selectivity>
         </div> 
       </div>
      </fieldset>
     </div>
    </div>
<div class="row panel-body">
 <div align="center"> 
 <security:authorize access="hasRole('${form_code}_${view}')">
<button data-ng-click="getMloSlotMapByPortIsoCode(portIsoCode)" class="btn btn-primary" type="button">
                <i class=""></i> View</button></security:authorize>
                 <security:authorize access="hasRole('${form_code}_${delete}')">
                <button ng-click="deleteMloSlotMapping(portIsoCode)" class="btn btn-danger" type="button">
                <i class="fa fa-trash-o"></i> Delete</button>
                </security:authorize>
                </div>
</div>
				<div class="wrapper-md" ng-show="isPortShow">
 <div class="panel panel-default">
  <section widget-grid id="widget-grid">
   <div class="row ">
    <article class="col-sm-12">
     <div>
      <div class="panel-body ">
       <div class="widget-body no-padding ">
        <div class="table-responsive ">
         <table class="table table-striped b-t b-light table-hover dataTable no-footer">
          <thead class="dataTables-Main-Head">
           <tr>
            <th class="width_30 text-center" >Cust Short Name</th>
            <th class="width_30 text-center" >Port ISO Code</th>
            <th class="width_30 text-center">Cust ISO Code</th>
           </tr>
          </thead>
          <tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="mloSlotMapDtl in portwiseMloSlotMapList track by $index">
            <td class="width_30 text-center">
            <label >
            {{mloSlotMapDtl.mloShortName}}</label>
           
            </td>
            <td class="width_30 text-center">
            <label  style="width: 100%">
            {{mloSlotMapDtl.portIsoCode}}</label>
            
            </td>
            <td class="width_30 text-center">
            	<label  style="width: 100%">
            {{mloSlotMapDtl.mloIsoCode}}</label>
            
            </td>
            
           </tr>
            </tbody>
         </table>
        </div>
       </div>
      </div>
     </div>
    </article>
   </div>
  </section>
 </div>
</div>
          </div></div></div>
 </tab>
        </tabset></div></div>