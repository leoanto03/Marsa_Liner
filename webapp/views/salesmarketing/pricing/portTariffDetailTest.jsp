
<div class="wrapper-md">
<%--  <div class="panel panel-default panel-default-form">
 <%@include file="/views/layout/panel-header-form.jsp"%> --%>
  <div class="panel-heading panel-heading-form font-bold">
    <ol class="breadcrumb padding-left-0">
    <li>
     <a> Finance </a>
    </li>
    <li>
     <a>Control Screen</a>
    </li>
     <li>
     <a>Tariff</a>
    </li>
    <li>
     <a>Port Tariff Detail</a>
    </li>
   </ol>
  </div>
   <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Vessel</label>
        <div class="col-md-7">
        <!--  <select class="form-control input-sm" id="vessel" ng-model="porttariff.vessel" ng-options="c.vesselName for c in vesselList"
          ng-change="onSelectVessel(porttariff.vessel)">
          <option value="" selected="selected">Select</option>
         </select> -->
          <selectivity list="vesselList" property="vessel" id="vessel_id" object="porttariff.vessel"></selectivity>
        </div>
       </div>
    
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Voyage</label>
        <div class="col-md-7 ">
   <!--       <select class="form-control input-sm" id="voyage" ng-model="porttariff.voyage" ng-options="c.voyageCode for c in voyageList"
          ng-change="onSelectVoyage(porttariff.voyage)">
          <option value="" selected="selected">Select</option>
         </select> -->
          <selectivity list="voyageList" property="voyage" id="voyage_id" object="porttariff.voyage"></selectivity>
        </div>
       </div>
       </fieldset>
       </div>

    </div>

   </form>
     <ul class="nav nav-tabs" role="tablist" >
         <li role="presentation" class="active" >
    <a href ng-click="tab =  0" style="background-color: #cccc10;"   aria-controls="home" role="tab" data-toggle="tab">Rotation</a></li>
    <li role="presentation" ng-repeat="(tIndex, table) in tabdata" >
    <a href ng-click="tabclick(tIndex)"  style="background-color: #cc7110;" aria-controls="home" role="tab" data-toggle="tab">{{table.portCode}}</a>
    </li>
   
  </ul>
 
   
      <div ng-show="tab == 0">
    <div style="overflow: scroll; overflow-x:hidden;overflow-y:hidden">
              <div id="detailsdata" class="handsontable" ></div></div>
         </div>
          <div ng-repeat="(tIndex, table) in tabdata">     
   <div ng-show="tab == {{tIndex+1}}">
   <div style="overflow: scroll; overflow-x:hidden;overflow-y:hidden">
              <div id="detailsdata{{tIndex}}{{table.portCode}}" class="handsontable" ></div></div>
        </div>
        
        </div>
  </div>
 </div>
</div>
